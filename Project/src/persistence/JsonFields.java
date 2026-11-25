package persistence;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

final class JsonFields {
	private JsonFields() {
	}

	static JsonObject object(JsonElement value, String name) {
		if (value == null || !value.isJsonObject())
			throw new IllegalArgumentException(name + " Ska vara ett JSON-objekt.");
		return value.getAsJsonObject();
	}

	static JsonArray array(JsonObject data, String name) {
		var value = data.get(name);
		if (value == null || !value.isJsonArray())
			throw new IllegalArgumentException(name + " Ska vara ett JSON-objekt.");
		return value.getAsJsonArray();
	}

	static String string(JsonObject data, String name) {
		var value = data.get(name);
		if (value == null || !value.isJsonPrimitive()
				|| !value.getAsJsonPrimitive().isString())
			throw new IllegalArgumentException(name + " ska vara en sträng.");
		return value.getAsString();
	}

	static double numberDbl(JsonObject data, String name) {
		var value = data.get(name);
		if (value == null || !value.isJsonPrimitive()
				|| !value.getAsJsonPrimitive().isNumber())
			throw new IllegalArgumentException(name + " ska vara ett tal.");
		double number = value.getAsDouble();
		if (!Double.isFinite(number))
			throw new IllegalArgumentException(name + " ska vara ett ändligt tal.");
		return number;
	}

	static int numberInt(JsonObject data, String name) {
		var value = data.get(name);
		if (value == null || !value.isJsonPrimitive()
				|| !value.getAsJsonPrimitive().isNumber())
			throw new IllegalArgumentException(name + " ska vara ett tal.");
		int number = value.getAsInt();
		if (!Double.isFinite(number))
			throw new IllegalArgumentException(name + " ska vara ett ändligt tal.");
		return number;
	}

	static float numberFlt(JsonObject data, String name) {
		var value = data.get(name);
		if (value == null || !value.isJsonPrimitive()
				|| !value.getAsJsonPrimitive().isNumber())
			throw new IllegalArgumentException(name + " ska vara ett tal.");
		float number = value.getAsFloat();
		if (!Double.isFinite(number))
			throw new IllegalArgumentException(name + " ska vara ett ändligt tal.");
		return number;
	}

	static void version(JsonObject data) {
		var value = data.get("formatVersion");
		if (value == null || !value.isJsonPrimitive()
				|| !value.getAsJsonPrimitive().isNumber()
				|| value.getAsBigDecimal().compareTo(java.math.BigDecimal.ONE) != 0)
			throw new IllegalArgumentException("formatVersion ska vara 1.");
	}

}
