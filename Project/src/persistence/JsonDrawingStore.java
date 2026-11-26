package persistence;

import java.util.Objects;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import figures.Figure;
import figures.FigureData;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class JsonDrawingStore implements DrawingStore {
	private final FigureMapper mapper;

	public JsonDrawingStore(FigureMapper mapper) {
		this.mapper = Objects.requireNonNull(mapper, "mapper");
	}

	private static final Gson JSON = new GsonBuilder()
			.setStrictness(Strictness.STRICT).disableJdkUnsafe().setPrettyPrinting().create();

	public void save(Path file, List<? extends Figure> figures) throws IOException {
		Objects.requireNonNull(file, "file");
		var root = new JsonObject();
		root.addProperty("formatVersion", 1);
		var jsonFigures = new JsonArray();
		for (Figure figure : Objects.requireNonNull(figures, "figures")) {
			FigureData values = figure.toData();
			JsonObject figureJson = mapper.write(values);
			jsonFigures.add(figureJson);
		}
		root.add("figures", jsonFigures);

		// Bygg data före filändring. Skriv till en syskonfil innan målet ersätts.
		Path target = file.toAbsolutePath();
		Path temporary = Files.createTempFile(target.getParent(), ".ritning-", ".tmp");
		try {
			try (Writer writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) {
				JSON.toJson(root, writer);
			}
			Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
		} finally {
			Files.deleteIfExists(temporary);
		}
	}

	public List<Figure> load(Path file) throws IOException {
		try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
			JsonElement tree = JSON.fromJson(reader, JsonElement.class);
			JsonObject root = JsonFields.object(tree, "Dokumentet");
			JsonFields.version(root);
			JsonArray jsonFigures = JsonFields.array(root, "figures");
			var figures = new ArrayList<Figure>();
			for (JsonElement element : jsonFigures) {
				JsonObject figureJson = JsonFields.object(element, "Figurposten");
				FigureData values = mapper.read(figureJson);
				Figure figure = values.toFigure();
				figures.add(figure);
			}
			return List.copyOf(figures);
		} catch (JsonParseException | IllegalArgumentException error) {
			throw new IOException("Ogiltig ritningsfil: " + error.getMessage(), error);
		}
	}
}
