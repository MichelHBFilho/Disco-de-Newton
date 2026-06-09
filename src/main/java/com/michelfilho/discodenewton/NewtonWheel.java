package com.michelfilho.discodenewton;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.w3c.dom.css.Rect;


import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import static javafx.application.Application.launch;

public class NewtonWheel extends Application {

    private final ColorProperty currentColor;

    private final WheelPane wheelPane;
    private final ColorRectanglePane colorRectanglePane;
    private final ControlsPane controlsPane;

    public NewtonWheel() {
        this.currentColor = new ColorProperty(new ColorAdapter(Color.RED));

        wheelPane = new WheelPane(currentColor);

        colorRectanglePane = new ColorRectanglePane(currentColor);

        controlsPane = new ControlsPane(currentColor, wheelPane::toggleAuxArrows);
    }

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setCenter(wheelPane);
        root.setTop(colorRectanglePane);
        root.setBottom(controlsPane);
        BorderPane.setAlignment(controlsPane, Pos.CENTER);

        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 650, 650);

        stage.setScene(scene);
        stage.setTitle("Roda de Newton");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}