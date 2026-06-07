package com.michelfilho.discodenewton;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import org.w3c.dom.css.Rect;


import java.util.ArrayList;
import java.util.List;

import static javafx.application.Application.launch;

public class NewtonWheel extends Application {

    private ColorRectangle colorRectangle;
    private ColorRectangle complementaryRectangle;
    private List<ColorRectangle> analog;
    private List<ColorRectangle> triadic;

    private List<Group> auxArrows = new ArrayList<>();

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
        Group arrow = new Group(l1, l2, l3);
        arrow.setLayoutX(250);
        arrow.setLayoutY(250);
        return arrow;
    }

    private void toggleAuxArrows() {
        for(Group i : auxArrows) {
            i.setOpacity(i.getOpacity() > 0.5 ? 0 : 1);
        }
    }

    private Pane newtonWheel() {
        Canvas canvas = new Canvas(500, 500);
        GraphicsContext gc = canvas.getGraphicsContext2D();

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

        this.auxArrows.add(complementaryColor);
        this.auxArrows.addAll(triadic);
        this.auxArrows.addAll(analogColors);

        Group arrows = new Group(
                mainArrow,
                triadic.get(0),
                triadic.get(1),
                complementaryColor,
                analogColors.get(0),
                analogColors.get(1)
        );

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

        return new Pane(canvas, arrows);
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

        TextField hexField = new TextField();

        Button btnReady = new Button("Pronto!");
        Button btnToggle = new Button("Alternar setas");

        btnReady.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                currentColor = ColorAdapter.valueOf(hexField.getText());
                arrowRotation.setAngle(currentColor.getColor().getHue());
                updateColorRectangles();
            }
        });

        btnToggle.setOnAction(actionEvent -> toggleAuxArrows());

        VBox root = new VBox();
        root.getChildren().addAll(rectangles, newtonWheel(), hexField, btnReady, btnToggle);

        Scene scene = new Scene(root, 600, 600);

        stage.setScene(scene);
        stage.setTitle("Roda de Newton");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}