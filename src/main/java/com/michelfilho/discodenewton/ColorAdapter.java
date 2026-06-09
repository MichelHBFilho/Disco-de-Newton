package com.michelfilho.discodenewton;

import javafx.scene.paint.Color;

import java.util.List;

public class ColorAdapter {

    private Color color;
    private Color complementaryColor;
    private List<Color> triadicColors;
    private List<Color> analogColors;

    public ColorAdapter(Color color) {
        this.setColor(color);
    }

    public static ColorAdapter valueOf(String string) {
        return new ColorAdapter(Color.valueOf(string));
    }

    public static ColorAdapter of(Color color) {
        return new ColorAdapter(color);
    }

    public Color getComplementaryColor() {
        return complementaryColor;
    }

    public List<Color> getAnalogColors() {
        return analogColors;
    }

    public List<Color> getTriadicColors() {
        return triadicColors;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
        this.analogColors = ColorCalculator.getAnalog(color);
        this.complementaryColor = ColorCalculator.getComplementary(color);
        this.triadicColors = ColorCalculator.getTriadic(color);
    }
}
