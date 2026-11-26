package persistence;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import figures.Triangle;
import geometry.Point2;

public class TriangleCodec implements FigureCodec<Triangle.Data> {
		public String type() {
		return "triangle";
	}

	public Class<Triangle.Data> dataClass() {
		return Triangle.Data.class;
	}

	public JsonObject write(Triangle.Data value, FigureMapper mapper) {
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

	public Triangle.Data read(JsonObject json, FigureMapper mapper) {
		Point2[] vertices = new Point2[3];
		var jsonVertices = JsonFields.array(json, "vertices");

		if (jsonVertices.size() != vertices.length) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < vertices.length; i++) {
			vertices[i] = PointJson.read(
				JsonFields.object(jsonVertices.get(i), "vertices[" + i + "]")
			);
		}	

		return new Triangle.Data(vertices, JsonFields.numberInt(json, "rgb"), 
		JsonFields.numberFlt(json, "line weight"));
	}
}
