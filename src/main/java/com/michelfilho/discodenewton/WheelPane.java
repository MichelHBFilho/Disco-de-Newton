package com.michelfilho.discodenewton;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

import java.util.List;

public class WheelPane extends StackPane {

    private Group wheel = new Group();
    private Group mainArrow;
    private Group auxArrows;
    private Rotate arrowRotation;

    private ColorProperty colorProperty;

    public WheelPane(ColorProperty color) {
        super();

        getArrows();
        newtonWheel();

        Group ui = new Group(wheel, mainArrow, auxArrows);

        this.getChildren().addAll(ui);

        this.colorProperty = color;

        wheel.setOnMouseClicked(mouseEvent -> {
            double finalAngle =
                    Math.atan2(mouseEvent.getY(), mouseEvent.getX())
                            * (180 / Math.PI);

            this.animateArrowRotate(finalAngle);

            colorProperty.setCurrentColor(ColorAdapter.of(
                    Color.hsb(
                            finalAngle,
                            colorProperty.getCurrentColor().getColor().getSaturation(),
                            colorProperty.getCurrentColor().getColor().getBrightness()
                    )
            ));
        });

        colorProperty.addListener((observable, oldValue, newValue) -> {
            this.animateArrowRotate(newValue.getColor().getHue());
            updateSaturationBrightness(newValue);
        });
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
        mainArrow = createArrow(5);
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

    public void animateArrowRotate(double targetAngle) {
        KeyValue keyValue = new KeyValue(arrowRotation.angleProperty(), targetAngle);

        KeyFrame keyFrame = new KeyFrame(Duration.seconds(0.5), keyValue);

        Timeline timeline = new Timeline(keyFrame);
        timeline.play();
    }

    private void newtonWheel() {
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
    }

    public void toggleAuxArrows() {
        double targetOpacity = auxArrows.getOpacity() > 0.5 ? 0.0 : 1.0;

        FadeTransition fade = new FadeTransition(Duration.seconds(0.5), auxArrows);
        fade.setToValue(targetOpacity);
        fade.play();
    }

    public void updateSaturationBrightness(ColorAdapter color) {
        double targetSaturation = color.getColor().getSaturation();
        double targetBrightness = color.getColor().getBrightness();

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

}
