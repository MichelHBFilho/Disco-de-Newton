package com.michelfilho.discodenewton;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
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

    private ColorRectangle colorRectangle;
    private ColorRectangle complementaryRectangle;
    private List<ColorRectangle> analog;
    private List<ColorRectangle> triadic;

    private Group auxArrows;

    private Rotate arrowRotation;
    private ColorAdapter currentColor;

    public NewtonWheel() {
        this.currentColor = new ColorAdapter(Color.valueOf("#FF0000"));
        colorRectangle = new ColorRectangle(currentColor.getColor(), "Cor");
        complementaryRectangle = new ColorRectangle(currentColor.getComplementaryColor(), "Complementar");
        analog = List.of(
                new ColorRectangle(currentColor.getAnalogColors().get(0), "Análoga 1"),
                new ColorRectangle(currentColor.getAnalogColors().get(1), "Análoga 2")
        );
        triadic = List.of(
                new ColorRectangle(currentColor.getTriadicColors().get(0), "Tríadica 1"),
                new ColorRectangle(currentColor.getTriadicColors().get(1), "Tríadica 2")
        );
    }

    private void updateColorRectangles() {
        colorRectangle.updateColor(currentColor.getColor());
        complementaryRectangle.updateColor(currentColor.getComplementaryColor());
        analog.get(0).updateColor(currentColor.getAnalogColors().get(0));
        analog.get(1).updateColor(currentColor.getAnalogColors().get(1));
        triadic.get(0).updateColor(currentColor.getTriadicColors().get(0));
        triadic.get(1).updateColor(currentColor.getTriadicColors().get(1));
    }

    private Group createArrow(double strokeWidth) {
        Line l1 = new Line(0, 0, 150, 0);
        Line l2 = new Line(150, 0, 130, -10);
        Line l3 = new Line(150, 0, 130, 10);
        l1.setStrokeWidth(strokeWidth);
        l2.setStrokeWidth(strokeWidth);
        l3.setStrokeWidth(strokeWidth);
        return new Group(l1, l2, l3);
    }

    private Pane newtonWheel() {
        Group wheel = new Group();

        Group mainArrow = createArrow(5);
        List<Group> triadic = List.of(
                createArrow(2.5),
                createArrow(2.5)
        );
        Group complementaryColor = createArrow(2.5);
        List<Group> analogColors = List.of(
                createArrow(2.5),
                createArrow(2.5)
        );

        arrowRotation = new Rotate(0, 0, 0);
        mainArrow.getTransforms().add(arrowRotation);
        triadic.get(0).getTransforms().addAll(arrowRotation, new Rotate(120));
        triadic.get(1).getTransforms().addAll(arrowRotation, new Rotate(240));
        complementaryColor.getTransforms().addAll(arrowRotation, new Rotate(180));
        analogColors.get(0).getTransforms().addAll(arrowRotation, new Rotate(30));
        analogColors.get(1).getTransforms().addAll(arrowRotation, new Rotate(330));

        this.auxArrows = new Group(
                complementaryColor,
                triadic.get(0),
                triadic.get(1),
                analogColors.get(0),
                analogColors.get(1)
        );

        auxArrows.setOpacity(0);

        Group arrows = new Group(
                mainArrow,
                this.auxArrows
        );

        for (double i = 0; i < 360; i += 0.25) {
            double angle = Math.toRadians(i);

            Line line = new Line(
                    0, 0,
                    150 * Math.cos(angle),
                    150 * Math.sin(angle)
            );

            line.setStroke(Color.hsb(i, 1, 1));

            wheel.getChildren().add(line);
        }

        Group newtonWheel = new Group(wheel, arrows);

        return new StackPane(newtonWheel);
    }

    @Override
    public void start(Stage stage) {

        HBox rectangles = new HBox(
                colorRectangle,
                complementaryRectangle,
                analog.getFirst(),
                analog.get(1),
                triadic.getFirst(),
                triadic.get(1)
        );
        rectangles.alignmentProperty().set(Pos.CENTER);

        TextField hexField = new TextField();
        hexField.setAlignment(Pos.CENTER);
        hexField.setMaxSize(100, 20);
        hexField.setText("#");

        Button btnReady = new Button("Pronto!");
        Button btnToggle = new Button("Alternar setas");

        btnReady.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if(hexField.getText().isBlank() ||
                        !hexField.getText().matches("^#[0-9A-F]{6}$") ||
                        hexField.getText().equals("#000000") ||
                        hexField.getText().equals("#FFFFFF")) {
                    hexField.setText("#");
                    return;
                }

                currentColor = ColorAdapter.valueOf(hexField.getText());

                double targetAngle = currentColor.getColor().getHue();

                KeyValue keyValue = new KeyValue(arrowRotation.angleProperty(), targetAngle);

                KeyFrame keyFrame = new KeyFrame(Duration.seconds(0.5), keyValue);

                Timeline timeline = new Timeline(keyFrame);
                timeline.play();

                updateColorRectangles();
            }
        });

        btnToggle.setOnAction(actionEvent -> {
            double targetOpacity = auxArrows.getOpacity() > 0.5 ? 0.0 : 1.0;

            FadeTransition fade = new FadeTransition(Duration.seconds(0.5), auxArrows);
            fade.setToValue(targetOpacity);
            fade.play();
        });

        HBox btns = new HBox(btnReady, btnToggle);
        btns.setSpacing(50);
        btns.setAlignment(Pos.CENTER);
        VBox controls = new VBox(hexField, btns);
        controls.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setCenter(newtonWheel());
        root.setTop(rectangles);
        root.setBottom(controls);
        BorderPane.setAlignment(controls, Pos.CENTER);

        Scene scene = new Scene(root, 600, 600);

        stage.setScene(scene);
        stage.setTitle("Roda de Newton");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}