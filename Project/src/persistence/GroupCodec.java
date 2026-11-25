package persistence;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import figures.CompositeFigure;
import figures.FigureData;
import java.util.ArrayList;

public class GroupCodec implements FigureCodec<CompositeFigure.Data> {
	public String type() {
		return "group";
	}

	public Class<CompositeFigure.Data> dataClass() {
		return CompositeFigure.Data.class;
	}

	public JsonObject write(CompositeFigure.Data value, FigureMapper mapper) {
		var parts = new JsonArray();
		for (FigureData part : value.parts())
			parts.add(mapper.write(part));
		var json = new JsonObject();
		json.add("parts", parts);
		return json;
	}

	public CompositeFigure.Data read(JsonObject json, FigureMapper mapper) {
		var parts = new ArrayList<FigureData>();
		for (var value : JsonFields.array(json, "parts"))
			parts.add(mapper.read(JsonFields.object(value, "Del")));
		return new CompositeFigure.Data(parts);
	}
}
