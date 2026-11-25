package persistence;

import com.google.gson.JsonObject;
import geometry.Point2;

public class PointJson {
	private PointJson() {}

	static JsonObject write(Point2 value) {
		var data = new JsonObject();
		data.addProperty("x", value.x());
		data.addProperty("y", value.y());
		return data;
	}

	static Point2 read(JsonObject data) {
		return new Point2(JsonFields.numberDbl(data, "x"), JsonFields.numberDbl(data, "y"));
	}

	static Point2 read(JsonObject data, String name) {
		return read(JsonFields.object(data.get(name), name));
	}
}
