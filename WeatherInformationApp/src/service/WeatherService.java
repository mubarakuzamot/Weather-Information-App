

package service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import model.WeatherData;

public class WeatherService {

    // Replace this with your own API key
    private static final String API_KEY = "YOUR_OPENWEATHER_API_KEY";

    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/weather";

    private HttpClient client;

    public WeatherService() {
        client = HttpClient.newHttpClient();
    }

    public WeatherData getWeather(String city)
            throws IOException, InterruptedException {

        String url = BASE_URL
                + "?q=" + URLEncoder.encode(city, StandardCharsets.UTF_8)
                + "&appid=" + API_KEY
                + "&units=metric";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Unable to retrieve weather data.");
        }

        JsonObject json =
                JsonParser.parseString(response.body()).getAsJsonObject();

        WeatherData data = new WeatherData();

        data.setCity(json.get("name").getAsString());

        JsonObject main = json.getAsJsonObject("main");

        data.setTemperature(main.get("temp").getAsDouble());

        data.setHumidity(main.get("humidity").getAsInt());

        JsonObject wind = json.getAsJsonObject("wind");

        data.setWindSpeed(wind.get("speed").getAsDouble());

        JsonArray weatherArray = json.getAsJsonArray("weather");

        JsonObject weather = weatherArray.get(0).getAsJsonObject();

        data.setDescription(weather.get("description").getAsString());

        data.setIconCode(weather.get("icon").getAsString());

        return data;
    }
}