package com.michelfilho.discodenewton;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class ColorRectangle extends VBox {

    private final Rectangle rectangle;
    private final Label labelColor;
    private final Label labelName;
    private Color color;

    public ColorRectangle(Color color, String labelName) {
        this.rectangle = new Rectangle(100, 100);
        this.rectangle.setFill(color);
        this.labelColor = new Label(ColorCalculator.toHex(color));
        this.labelName = new Label(labelName);
        this.color = color;

        getChildren().addAll(this.rectangle, this.labelColor, this.labelName);
    }

    public void setColor(Color color) {
        this.rectangle.setFill(color);
        this.labelColor.setText(ColorCalculator.toHex(color));
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }
}
