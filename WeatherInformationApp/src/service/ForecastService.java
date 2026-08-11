package service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import model.ForecastData;

public class ForecastService {

    // Use the SAME API key you used in WeatherService
    private static final String API_KEY = "YOUR-WEATHER-API-KEY";

    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/forecast";

    private HttpClient client = HttpClient.newHttpClient();

    public List<ForecastData> getForecast(String city)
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
            throw new IOException("Unable to retrieve forecast.");
        }

        JsonObject json =
                JsonParser.parseString(response.body()).getAsJsonObject();

        JsonArray list = json.getAsJsonArray("list");

        List<ForecastData> forecast = new ArrayList<>();

        LocalDate lastDate = null;

        for (int i = 0; i < list.size(); i++) {

            JsonObject item = list.get(i).getAsJsonObject();

            String dateTime = item.get("dt_txt").getAsString();

            if (!dateTime.contains("12:00:00")) {
                continue;
            }

            LocalDate date =
                    LocalDate.parse(dateTime.substring(0, 10));

            if (lastDate != null && lastDate.equals(date)) {
                continue;
            }

            lastDate = date;

            double temp =
                    item.getAsJsonObject("main")
                            .get("temp")
                            .getAsDouble();

            String description =
                    item.getAsJsonArray("weather")
                            .get(0)
                            .getAsJsonObject()
                            .get("description")
                            .getAsString();

            String day =
                    date.getDayOfWeek()
                            .getDisplayName(TextStyle.SHORT,
                                    Locale.ENGLISH);

            forecast.add(new ForecastData(day, temp, description));

            if (forecast.size() == 5)
                break;
        }

        return forecast;
    }
}