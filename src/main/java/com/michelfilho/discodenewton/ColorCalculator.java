package com.michelfilho.discodenewton;

import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ColorCalculator {

    public static String toHex(Color color) {
        return String.format(
                "#%02X%02X%02X",
                (int) Math.round(color.getRed() * 255),
                (int) Math.round(color.getGreen() * 255),
                (int) Math.round(color.getBlue() * 255)
        );

    }

    public static List<Color> getAnalog(Color color) {
        List<Color> analogColors = new ArrayList<>();

        analogColors.add(
                Color.hsb(color.getHue() + 30, color.getSaturation(), color.getBrightness())
        );

        analogColors.add(
                Color.hsb(color.getHue() - 30, color.getSaturation(), color.getBrightness())
        );

        return analogColors;
    }

    public static Color getComplementary(Color color) {
        return Color.hsb(color.getHue() + 180, color.getSaturation(), color.getBrightness());
    }

    public static List<Color> getTriadic(Color color) {
        List<Color> triadicColors = new ArrayList<>();

        triadicColors.add(
                Color.hsb(color.getHue() + 120, color.getSaturation(), color.getBrightness())
        );

        triadicColors.add(
                Color.hsb(color.getHue() - 120, color.getSaturation(), color.getBrightness())
        );

        return triadicColors;
    }

}
