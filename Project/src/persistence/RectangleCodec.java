package persistence;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import figures.Rectangle;
import geometry.Point2;

public class RectangleCodec implements FigureCodec<Rectangle.Data> {
	public String type() {
		return "rectangle";
	}

	public Class<Rectangle.Data> dataClass() {
		return Rectangle.Data.class;
	}

	public JsonObject write(Rectangle.Data value, FigureMapper mapper) {
		var json = new JsonObject();
		var vertices = new JsonArray();

		for (Point2 point : value.vertices()) {
			vertices.add(PointJson.write(point));
		}

		json.add("vertices", vertices);
		json.addProperty("color", value.rgb());
		json.addProperty("line weight", value.lineWeight());
		return json;
	}

	public Rectangle.Data read(JsonObject json, FigureMapper mapper) {
		Point2[] vertices = new Point2[4];
		var jsonVertices = JsonFields.array(json, "vertices");

		if (jsonVertices.size() != vertices.length) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < vertices.length; i++) {
			vertices[i] = PointJson.read(
				JsonFields.object(jsonVertices.get(i), "vertices[" + i + "]")
			);
		}	

		return new Rectangle.Data(vertices,JsonFields.numberInt(json, "rgb"), 
		JsonFields.numberFlt(json, "line weight"));
	}
}
