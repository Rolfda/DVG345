package demo;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

/** Kan kopieras separat till det egna projektet för att kontrollera Gson. */
public final class GsonKontroll {
	public static void main(String[] args) {
		var data = new JsonObject();
		data.addProperty("message", "Hej från mitt projekt");
		var gson = new Gson();
		String json = gson.toJson(data);
		System.out.println(json);
		JsonObject copy = gson.fromJson(json, JsonObject.class);
		System.out.println(copy.get("message").getAsString());
	}
}