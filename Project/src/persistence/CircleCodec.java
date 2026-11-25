package persistence;

import com.google.gson.JsonObject;
import figures.Circle;

public final class CircleCodec implements  FigureCodec<Circle.Data> {
	public String type() {
		return "circle";
	}

	public Class<Circle.Data> dataClass() {
		return Circle.Data.class;
	}

	public JsonObject write(Circle.Data value, FigureMapper mapper) {
		var json = new JsonObject();
		json.add("center", PointJson.write(value.center()));
		json.addProperty("radius", value.radius());
		json.addProperty("color", value.rgb());
		json.addProperty("line weight", value.lineWeight());
		return json;
	}

	public Circle.Data read(JsonObject json, FigureMapper mapper) {
		return new Circle.Data(PointJson.read(json, "center"), JsonFields.numberDbl(json, "radius"), 
		JsonFields.numberInt(json, "rgb"), JsonFields.numberFlt(json, "line weight"));
	}
}
