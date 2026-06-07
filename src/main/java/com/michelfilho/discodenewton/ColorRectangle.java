package com.michelfilho.discodenewton;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class ColorRectangle extends VBox {

    private final Rectangle rectangle;
    private final Label labelColor;
    private final Label labelName;


    public ColorRectangle(Color color, String labelName) {
        this.rectangle = new Rectangle(100, 100);
        this.rectangle.setFill(color);
        this.labelColor = new Label(ColorCalculator.toHex(color));
        this.labelName = new Label(labelName);

        getChildren().addAll(this.rectangle, this.labelColor, this.labelName);
    }

    public void updateColor(Color color) {
        this.rectangle.setFill(color);
        this.labelColor.setText(ColorCalculator.toHex(color));
    }
}
