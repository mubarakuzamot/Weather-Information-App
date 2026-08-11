package model;

public class ForecastData {

    private String day;
    private double temperature;
    private String description;

    public ForecastData(String day,
                        double temperature,
                        String description) {

        this.day = day;
        this.temperature = temperature;
        this.description = description;
    }

    public String getDay() {
        return day;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getDescription() {
        return description;
    }
}