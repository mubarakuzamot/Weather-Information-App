package application;

import controller.WeatherController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.WeatherGUI;

public class WeatherApp extends Application {


    public void start(Stage stage) {

        WeatherGUI gui = new WeatherGUI();

        new WeatherController(gui);

        Scene scene = new Scene(gui.getRoot(), 900, 650);

        stage.setTitle("Weather Information App");

        stage.setScene(scene);

        stage.show();

    }

    public static void main(String[] args) {

        launch(args);

    }

}