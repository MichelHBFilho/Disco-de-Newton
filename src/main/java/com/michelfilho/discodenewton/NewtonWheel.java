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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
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
    private Group wheel;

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

    private Group getArrows() {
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

        return new Group(
                mainArrow,
                this.auxArrows
        );
    }

    private Pane newtonWheel() {
        wheel = new Group();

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

        wheel.setOnMouseClicked(mouseEvent -> {
            double finalAngle =
                    Math.atan2(mouseEvent.getY(), mouseEvent.getX())
                            * (180 / Math.PI);
            animateArrowRotate(finalAngle);

            currentColor = new ColorAdapter(Color.hsb(finalAngle, currentColor.getColor().getSaturation(), currentColor.getColor().getBrightness()));

            updateColorRectangles();

        });

        Group newtonWheel = new Group(wheel, getArrows());

        return new StackPane(newtonWheel);
    }

    private void updateSaturationBrightness() {
        double targetSaturation = currentColor.getColor().getSaturation();
        double targetBrightness = currentColor.getColor().getBrightness();

        wheel.getChildren().forEach(node -> {

            if(node instanceof Line line) {
                Color targetColor = Color.hsb(((Color)line.getStroke()).getHue(), targetSaturation, targetBrightness);

                KeyValue keyValue = new KeyValue(line.strokeProperty(), targetColor);

                KeyFrame keyFrame = new KeyFrame(Duration.seconds(0.5), keyValue);

                Timeline timeline = new Timeline(keyFrame);
                timeline.play();
            }
        });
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

        VBox controls = getControls();

        BorderPane root = new BorderPane();
        root.setCenter(newtonWheel());
        root.setTop(rectangles);
        root.setBottom(controls);
        BorderPane.setAlignment(controls, Pos.CENTER);

        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 650, 650);

        stage.setScene(scene);
        stage.setTitle("Roda de Newton");
        stage.show();

        System.out.println(Color.valueOf("#440000").getBrightness());
    }

    private VBox getControls() {
        TextField hexField = new TextField();
        hexField.setAlignment(Pos.CENTER);
        hexField.setMaxSize(100, 20);
        hexField.setText("#");

        Label labelSliderSaturation = new Label("Saturação");
        Slider sliderSaturation = new Slider(0.25, 1, 1);

        sliderSaturation.valueProperty().addListener(value -> {
            Color now = this.currentColor.getColor();
            this.currentColor.setColor(Color.hsb(
                    now.getHue(),
                    sliderSaturation.getValue(),
                    now.getBrightness()
            ));
            updateColorRectangles();
            updateSaturationBrightness();
        });

        VBox saturation = new VBox(labelSliderSaturation, sliderSaturation);

        Label labelSliderBrightness = new Label("Brilho");
        Slider sliderBrightness = new Slider(0.25, 1, 1);

        sliderBrightness.valueProperty().addListener(value -> {
            Color now = this.currentColor.getColor();
            this.currentColor.setColor(Color.hsb(
                    now.getHue(),
                    now.getSaturation(),
                    sliderBrightness.getValue()
            ));
            updateColorRectangles();
            updateSaturationBrightness();
        });

        VBox brightness = new VBox(labelSliderBrightness, sliderBrightness);

        saturation.setMaxSize(300, 300);
        brightness.setMaxSize(300, 300);

        Button btnReady = new Button("Pronto!");
        Button btnToggle = new Button("Alternar setas");

        btnReady.setOnAction(actionEvent -> {
            if(hexField.getText().isBlank() ||
                    !hexField.getText().matches("^#[0-9A-Fa-f]{6}$") ||
                    ColorAdapter.valueOf(hexField.getText()).getColor().getSaturation() <= 0.25 ||
                    ColorAdapter.valueOf(hexField.getText()).getColor().getBrightness() <= 0.25) {
                hexField.setText("#");
                return;
            }

            currentColor = ColorAdapter.valueOf(hexField.getText());

            sliderSaturation.setValue(currentColor.getColor().getSaturation());
            sliderBrightness.setValue(currentColor.getColor().getBrightness());

            double targetAngle = currentColor.getColor().getHue();

            animateArrowRotate(targetAngle);

            updateColorRectangles();
            updateSaturationBrightness();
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



        VBox controls = new VBox(saturation, brightness, hexField, btns);
        controls.setAlignment(Pos.CENTER);
        controls.setSpacing(10);
        return controls;
    }

    private void animateArrowRotate(double targetAngle) {
        KeyValue keyValue = new KeyValue(arrowRotation.angleProperty(), targetAngle);

        KeyFrame keyFrame = new KeyFrame(Duration.seconds(0.5), keyValue);

        Timeline timeline = new Timeline(keyFrame);
        timeline.play();
    }

    public static void main(String[] args) {
        launch();
    }
}