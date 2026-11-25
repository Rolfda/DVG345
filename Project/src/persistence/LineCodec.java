package persistence;

import com.google.gson.JsonObject;
import figures.Line;

public final class LineCodec implements FigureCodec<Line.Data> {
	public String type() {
		return "line";
	}

	public Class<Line.Data> dataClass() {
		return Line.Data.class;
	}

	public JsonObject write(Line.Data value, FigureMapper mapper) {
		var json = new JsonObject();
		json.add("start", PointJson.write(value.start()));
		json.add("end", PointJson.write(value.end()));
		json.addProperty("color", value.rgb());
		json.addProperty("line weight", value.lineWeight());
		return json;
	}

	public Line.Data read(JsonObject json, FigureMapper mapper) {
		return new Line.Data(PointJson.read(json, "start"), PointJson.read(json, "end"),
		JsonFields.numberInt(json, "rgb"), JsonFields.numberFlt(json, "line weight"));
	}
}
