package util;

public class WeatherIconManager {

    public static String getWeatherIcon(String description) {

        description = description.toLowerCase();

        if (description.contains("clear"))
            return "☀";

        if (description.contains("cloud"))
            return "☁";

        if (description.contains("rain"))
            return "🌧";

        if (description.contains("drizzle"))
            return "🌦";

        if (description.contains("thunder"))
            return "⛈";

        if (description.contains("snow"))
            return "❄";

        if (description.contains("mist")
                || description.contains("fog")
                || description.contains("haze"))
            return "🌫";

        return "🌍";
    }
}