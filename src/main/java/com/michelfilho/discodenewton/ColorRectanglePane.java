package com.michelfilho.discodenewton;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.HBox;

import java.util.List;

public class ColorRectanglePane extends HBox {

    private ColorRectangle colorRectangle;
    private ColorRectangle complementaryRectangle;
    private List<ColorRectangle> analog;
    private List<ColorRectangle> triadic;

    public ColorRectanglePane(ColorProperty colorProperty) {
        ColorAdapter currentColor = colorProperty.getCurrentColor();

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

        colorProperty.addListener((observable, oldColor, newColor) -> {
            updateColorRectangles(newColor);
        });

        this.getChildren().addAll(
                colorRectangle,
                complementaryRectangle,
                analog.getFirst(),
                analog.get(1),
                triadic.getFirst(),
                triadic.get(1)
        );

        for(Node i : this.getChildren()) {
            if(i instanceof ColorRectangle rect) {
                rect.setOnMouseClicked((_) -> {
                    colorProperty.setCurrentColor(ColorAdapter.of(rect.getColor()));
                });
            }
        }

        this.alignmentProperty().set(Pos.CENTER);

    }

    private void updateColorRectangles(ColorAdapter newColor) {
        colorRectangle.setColor(newColor.getColor());
        complementaryRectangle.setColor(newColor.getComplementaryColor());
        analog.get(0).setColor(newColor.getAnalogColors().get(0));
        analog.get(1).setColor(newColor.getAnalogColors().get(1));
        triadic.get(0).setColor(newColor.getTriadicColors().get(0));
        triadic.get(1).setColor(newColor.getTriadicColors().get(1));
    }

}
