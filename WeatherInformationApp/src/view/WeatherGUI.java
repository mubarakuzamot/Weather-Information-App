package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import util.BackgroundManager;

public class WeatherGUI {

    private BorderPane root;

    private TextField cityField;

    private Button searchButton;

    private ComboBox<String> unitBox;

    private Label cityLabel;

    private Label tempLabel;

    private Label humidityLabel;

    private Label windLabel;

    private Label conditionLabel;

    private Label iconLabel;

    private GridPane forecastPane;

    private Label[] dayLabels;

    private Label[] tempForecastLabels;

    private Label[] iconForecastLabels;

    private ListView<String> historyList;


    public WeatherGUI() {

        // =====================================================
        // ROOT
        // =====================================================

        root = new BorderPane();

        root.getStyleClass().add("app-root");

        /*
         * Load CSS
         */
        if (getClass().getResource("/style.css") != null) {

            root.getStylesheets().add(
                    getClass()
                            .getResource("/style.css")
                            .toExternalForm()
            );
        }

        /*
         * Set dynamic background based on time of day
         */
        BackgroundManager.updateBackground(root);


        // =====================================================
        // HEADER
        // =====================================================

        VBox top = new VBox(10);

        top.getStyleClass().add("header");

        top.setAlignment(Pos.CENTER);

        top.setPadding(new Insets(12, 20, 12, 20));


        // Application title

        Label title = new Label("Weather Information");

        title.getStyleClass().add("app-title");


        // Subtitle

        Label subtitle = new Label(
                "Real-time weather information at your fingertips"
        );

        subtitle.getStyleClass().add("app-subtitle");


        // =====================================================
        // SEARCH AREA
        // =====================================================

        HBox inputBox = new HBox(10);

        inputBox.getStyleClass().add("search-area");

        inputBox.setAlignment(Pos.CENTER);


        // City input

        cityField = new TextField();

        cityField.setPromptText("Enter city name...");

        cityField.setPrefWidth(260);

        cityField.getStyleClass().add("search-field");


        // Search button

        searchButton = new Button("Search");

        searchButton.setPrefWidth(100);

        searchButton.getStyleClass().add("search-button");


        // Unit selector

        unitBox = new ComboBox<>();

        unitBox.getItems().addAll(
                "Celsius",
                "Fahrenheit"
        );

        unitBox.setValue("Celsius");

        unitBox.setPrefWidth(125);

        unitBox.getStyleClass().add("unit-box");


        inputBox.getChildren().addAll(
                cityField,
                searchButton,
                unitBox
        );


        top.getChildren().addAll(
                title,
                subtitle,
                inputBox
        );


        // =====================================================
        // MAIN CONTENT
        // =====================================================

        VBox center = new VBox(10);

        center.setAlignment(Pos.TOP_CENTER);

        center.setPadding(new Insets(10, 20, 15, 20));


        // =====================================================
        // CURRENT WEATHER CARD
        // =====================================================

        VBox weatherCard = new VBox(10);

        weatherCard.setAlignment(Pos.CENTER);

        weatherCard.setPadding(
                new Insets(15, 25, 15, 25)
        );

        weatherCard.getStyleClass().add("weather-card");


        // Weather icon

        iconLabel = new Label("☀");

        iconLabel.getStyleClass().add("weather-icon");


        // City

        cityLabel = new Label("Search for a city");

        cityLabel.getStyleClass().add("city-label");


        // Temperature

        tempLabel = new Label("Temperature: --");

        tempLabel.getStyleClass().add(
                "temperature-label"
        );


        // Weather condition

        conditionLabel = new Label(
                "Condition: --"
        );

        conditionLabel.getStyleClass().add(
                "condition-label"
        );


        // Humidity

        humidityLabel = new Label(
                "Humidity: --"
        );

        humidityLabel.getStyleClass().add(
                "weather-detail"
        );


        // Wind

        windLabel = new Label(
                "Wind Speed: --"
        );

        windLabel.getStyleClass().add(
                "weather-detail"
        );


        weatherCard.getChildren().addAll(
                iconLabel,
                cityLabel,
                tempLabel,
                conditionLabel,
                humidityLabel,
                windLabel
        );


        // =====================================================
        // FORECAST TITLE
        // =====================================================

        Label forecastTitle = new Label(
                "5-Day Forecast"
        );

        forecastTitle.getStyleClass().add(
                "forecast-title"
        );


        // =====================================================
        // FORECAST GRID
        // =====================================================

        forecastPane = new GridPane();

        forecastPane.setAlignment(Pos.CENTER);

        forecastPane.setHgap(8);

        forecastPane.setVgap(10);

        forecastPane.setPadding(
                new Insets(5, 0, 5, 0)
        );


        dayLabels = new Label[5];

        tempForecastLabels = new Label[5];

        iconForecastLabels = new Label[5];


        for (int i = 0; i < 5; i++) {

            // ---------------------------------------------
            // Forecast day
            // ---------------------------------------------

            dayLabels[i] = new Label("---");

            dayLabels[i].getStyleClass().add(
                    "forecast-day"
            );


            // ---------------------------------------------
            // Forecast icon
            // ---------------------------------------------

            iconForecastLabels[i] = new Label("☀");

            iconForecastLabels[i].getStyleClass().add(
                    "forecast-icon"
            );


            // ---------------------------------------------
            // Forecast temperature
            // ---------------------------------------------

            tempForecastLabels[i] = new Label(
                    "--°C"
            );

            tempForecastLabels[i].getStyleClass().add(
                    "forecast-temperature"
            );


            // ---------------------------------------------
            // Forecast card
            // ---------------------------------------------

            VBox dayBox = new VBox(8);

            dayBox.setAlignment(Pos.CENTER);

            dayBox.setPrefWidth(105);

            dayBox.setPrefHeight(95);

            dayBox.getStyleClass().add(
                    "forecast-card"
            );


            dayBox.getChildren().addAll(
                    dayLabels[i],
                    iconForecastLabels[i],
                    tempForecastLabels[i]
            );


            forecastPane.add(
                    dayBox,
                    i,
                    0
            );
        }


        // =====================================================
        // FORECAST CONTAINER
        // =====================================================

        VBox forecastSection = new VBox(8);

        forecastSection.setAlignment(
                Pos.CENTER
        );

        forecastSection.getChildren().addAll(
                forecastTitle,
                forecastPane
        );


        // =====================================================
        // ADD WEATHER + FORECAST TO CENTER
        // =====================================================

        center.getChildren().addAll(
                weatherCard,
                forecastSection
        );


        // =====================================================
        // HISTORY PANEL
        // =====================================================

        VBox right = new VBox(12);

        right.setPadding(
                new Insets(20, 20, 20, 10)
        );

        right.setPrefWidth(220);

        right.getStyleClass().add(
                "history-panel"
        );


        // History title

        Label historyTitle = new Label(
                "Recent Searches"
        );

        historyTitle.getStyleClass().add(
                "history-title"
        );


        // History list

        historyList = new ListView<>();

        historyList.setPrefHeight(300);

        historyList.setPrefWidth(190);

        historyList.getStyleClass().add(
                "history-list"
        );


        right.getChildren().addAll(
                historyTitle,
                historyList
        );


        // =====================================================
        // SET ROOT LAYOUT
        // =====================================================

        root.setTop(top);

        root.setCenter(center);

        root.setRight(right);

        /*
         * Give the main areas transparent backgrounds so
         * the dynamic weather image remains visible.
         */

        root.setPadding(
                new Insets(0)
        );
    }


    // =========================================================
    // GETTERS USED BY WEATHER CONTROLLER
    // =========================================================

    public TextField getCityField() {
        return cityField;
    }


    public Button getSearchButton() {
        return searchButton;
    }


    public ComboBox<String> getUnitBox() {
        return unitBox;
    }


    public Label getCityLabel() {
        return cityLabel;
    }


    public Label getTempLabel() {
        return tempLabel;
    }


    public Label getHumidityLabel() {
        return humidityLabel;
    }


    public Label getWindLabel() {
        return windLabel;
    }


    public Label getConditionLabel() {
        return conditionLabel;
    }


    public Label getIconLabel() {
        return iconLabel;
    }


    public ListView<String> getHistoryList() {
        return historyList;
    }


    public GridPane getForecastPane() {
        return forecastPane;
    }


    public Label[] getDayLabels() {
        return dayLabels;
    }


    public Label[] getTempForecastLabels() {
        return tempForecastLabels;
    }


    public Label[] getIconForecastLabels() {
        return iconForecastLabels;
    }


    public Parent getRoot() {
        return root;
    }
}