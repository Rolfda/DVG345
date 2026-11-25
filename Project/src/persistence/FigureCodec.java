package persistence;

import figures.FigureData;
import com.google.gson.JsonObject;

public interface FigureCodec<D extends FigureData> {
	String type();
	Class<D> dataClass();
	JsonObject write(D value, FigureMapper mapper);
	D read(JsonObject json, FigureMapper mapper);
}
