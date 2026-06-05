package com.michelfilho.discodenewton;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;


import java.util.ArrayList;
import java.util.List;

import static javafx.application.Application.launch;

public class NewtonWheel extends Application {

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(500, 500);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        for (int i = 0; i < 360; i++) {
            gc.setStroke(Color.hsb(i, 1.0, 1.0));
            gc.setLineWidth(2);

            double angle = Math.toRadians(i);

            gc.strokeLine(
                    250,
                    250,
                    250 + 150 * Math.cos(angle),
                    250 + 150 * Math.sin(angle)
            );
        }

        StackPane root = new StackPane(canvas);

        Scene scene = new Scene(root, 500, 500);

        stage.setScene(scene);
        stage.setTitle("Roda de Newton");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}