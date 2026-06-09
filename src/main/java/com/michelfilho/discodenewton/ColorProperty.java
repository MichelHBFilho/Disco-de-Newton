package com.michelfilho.discodenewton;

import javafx.beans.property.SimpleObjectProperty;

public class ColorProperty extends SimpleObjectProperty<ColorAdapter> {

    public ColorProperty(ColorAdapter initialValue) {
        super(initialValue);
    }

    public ColorAdapter getCurrentColor() {
        return this.get();
    }

    public void setCurrentColor(ColorAdapter color) {
        this.set(color);
    }

}
