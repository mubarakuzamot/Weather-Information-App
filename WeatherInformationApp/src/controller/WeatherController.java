package controller;

import java.util.List;

import javafx.scene.control.Alert;

import model.ForecastData;
import model.WeatherData;

import service.ForecastService;
import service.WeatherService;

import util.WeatherIconManager;

import view.WeatherGUI;

import util.UnitConverter;

import util.HistoryManager;


public class WeatherController {

    private WeatherGUI view;

    private WeatherService service;

    private ForecastService forecastService;
    
    private HistoryManager historyManager;


    public WeatherController(WeatherGUI view) {

        this.view = view;

        this.service = new WeatherService();

        this.forecastService = new ForecastService();
        
        this.historyManager = new HistoryManager();

        initializeEvents();
    }

    private void initializeEvents() {

        view.getSearchButton().setOnAction(e -> searchWeather());
        view.getUnitBox().setOnAction(e -> searchWeather());

    }

    private void searchWeather() {

        String city = view.getCityField().getText().trim();

        if (city.isEmpty()) {

            showError("Please enter a city.");

            return;

        }

        try {

            WeatherData weather = service.getWeather(city);

            view.getCityLabel().setText(weather.getCity());

            view.getTempLabel().setText(
                    "Temperature: "
                    + UnitConverter.formatTemperature(
                            weather.getTemperature(),
                            view.getUnitBox().getValue()));

            view.getHumidityLabel().setText(
                    "Humidity: "
                    + weather.getHumidity() + "%");

            view.getWindLabel().setText(
                    "Wind Speed: "
                    + UnitConverter.formatWind(
                            weather.getWindSpeed(),
                            view.getUnitBox().getValue()));

            view.getConditionLabel().setText(
                    "Condition: "
                    + weather.getDescription());
            
            view.getIconLabel().setText(
                    WeatherIconManager.getWeatherIcon(
                            weather.getDescription()));

            historyManager.addSearch(weather.getCity());

            view.getHistoryList()
                    .getItems()
                    .setAll(historyManager.getHistory());
            
            List<ForecastData> forecast =
                    forecastService.getForecast(city);

            for (int i = 0; i < forecast.size(); i++) {

                ForecastData day = forecast.get(i);

                view.getDayLabels()[i].setText(day.getDay());

                view.getTempForecastLabels()[i].setText(
                        String.format("%.0f°C",
                                day.getTemperature()));

                view.getIconForecastLabels()[i].setText(
                        WeatherIconManager.getWeatherIcon(
                                day.getDescription()));
            }

        }

        catch (Exception ex) {

            ex.printStackTrace();

            showError(
                    "Unable to retrieve weather.\n\n"
                    + "Check:\n"
                    + "• Internet connection\n"
                    + "• City name\n"
                    + "• API key");

        }

    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Weather App");

        alert.setHeaderText("Error");

        alert.setContentText(message);

        alert.showAndWait();

    }

}