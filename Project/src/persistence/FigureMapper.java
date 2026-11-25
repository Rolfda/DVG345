package persistence;

import figures.FigureData;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Två uppslag: Data-recordets Java-klass vid skrivning och filens typnyckel vid
 * läsning.
 */
public final class FigureMapper {
	private final Map<String, FigureCodec<?>> byType;
	private final Map<Class<? extends FigureData>, FigureCodec<?>> byClass;

	public FigureMapper(List<FigureCodec<?>> codecs) {
		var types = new HashMap<String, FigureCodec<?>>();
		var classes = new HashMap<Class<? extends FigureData>, FigureCodec<?>>();
		for (FigureCodec<?> codec : codecs) {
			Objects.requireNonNull(codec, "codec");
			if (codec.type() == null || codec.type().isBlank())
				throw new IllegalArgumentException("En kodare behöver en typnyckel.");
			if (types.putIfAbsent(codec.type(), codec) != null
					|| classes.putIfAbsent(codec.dataClass(), codec) != null)
				throw new IllegalArgumentException("Dubbelt registrerad typ eller dataklass.");
		}
		byType = Map.copyOf(types);
		byClass = Map.copyOf(classes);
	}

	public JsonObject write(FigureData value) {
		FigureCodec<?> codec = byClass.get(Objects.requireNonNull(value, "value").getClass());
		if (codec == null)
			throw new IllegalArgumentException("Ingen kodare för " + value.getClass().getSimpleName());
		return writeWith(codec, value);
	}

	/**
	 * Den kontrollerade casten är samlad vid formatgränsen. Inga instanceof-kedjor.
	 */
	private <T extends FigureData> JsonObject writeWith(FigureCodec<T> codec, FigureData value) {
		JsonObject fields = codec.write(codec.dataClass().cast(value), this);
		if (fields.has("type"))
			throw new IllegalArgumentException("Typnyckeln skrivs av FigureMapper.");
		var result = new JsonObject();
		result.addProperty("type", codec.type());
		for (var entry : fields.entrySet())
			result.add(entry.getKey(), entry.getValue());
		return result;
	}

	public FigureData read(JsonObject json) {
		String type = JsonFields.string(json, "type");
		FigureCodec<?> codec = byType.get(type);
		if (codec == null)
			throw new IllegalArgumentException("Okänd figurtyp.");
		return codec.read(json, this);
	}
}
