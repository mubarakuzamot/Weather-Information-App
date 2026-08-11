package util;

import java.time.LocalTime;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;

import javafx.scene.image.Image;

public class BackgroundManager {


    public static void updateBackground(Pane pane) {

        LocalTime time = LocalTime.now();

        String imagePath;


        if (time.isAfter(LocalTime.of(6,0))
                && time.isBefore(LocalTime.of(12,0))) {

            imagePath = "/backgrounds/morning.jpg";

        }

        else if (time.isAfter(LocalTime.of(12,0))
                && time.isBefore(LocalTime.of(17,0))) {

            imagePath = "/backgrounds/afternoon.jpg";

        }

        else if (time.isAfter(LocalTime.of(17,0))
                && time.isBefore(LocalTime.of(20,0))) {

            imagePath = "/backgrounds/evening.jpg";

        }

        else {

            imagePath = "/backgrounds/night.jpg";

        }


        Image image = new Image(
                BackgroundManager.class
                        .getResourceAsStream(imagePath));


        BackgroundImage background =
                new BackgroundImage(
                        image,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        BackgroundSize.DEFAULT);


        pane.setBackground(
                new Background(background));

    }

}