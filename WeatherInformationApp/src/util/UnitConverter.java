package util;

public class UnitConverter {

    public static double celsiusToFahrenheit(double celsius) {

        return (celsius * 9 / 5) + 32;

    }


    public static String formatTemperature(double temperature,
                                           String unit) {

        if (unit.equals("Fahrenheit")) {

            return String.format("%.1f °F",
                    celsiusToFahrenheit(temperature));

        }

        return String.format("%.1f °C",
                temperature);
    }


    public static double metersToKilometers(double meters) {

        return meters * 3.6;

    }


    public static String formatWind(double speed,
                                    String unit) {

        double kmh = metersToKilometers(speed);

        if (unit.equals("Fahrenheit")) {

            // Keep wind conversion independent,
            // but maintain current dropdown structure
            return String.format("%.1f km/h", kmh);

        }

        return String.format("%.1f km/h", kmh);

    }
}