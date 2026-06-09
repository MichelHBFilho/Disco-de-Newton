package com.michelfilho.discodenewton;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.function.Consumer;

public class ControlsPane extends VBox {

    private final ColorProperty colorProperty;

    private final TextField hexField;
    private final VBox saturationSlider;
    private final VBox brightnessSlider;
    private final Button btnReady;
    private final Button btnToggle;

    public ControlsPane(ColorProperty colorProperty, Runnable toggle) {
        this.colorProperty = colorProperty;
        this.hexField = getHexField();
        this.saturationSlider = getSaturationSlider();
        this.brightnessSlider = getBrightnesSlider();
        this.btnReady = getReadyButton();
        this.btnToggle = getToggleAuxArrowsButton(toggle);

        HBox btns = new HBox(
                btnReady, btnToggle
        );
        btns.setAlignment(Pos.CENTER);
        btns.setSpacing(50);

        this.getChildren().addAll(
                saturationSlider,
                brightnessSlider,
                hexField,
                btns
        );
        this.setAlignment(Pos.CENTER);
        this.setSpacing(10);
    }

    private VBox getSaturationSlider() {
        Label labelSliderSaturation = new Label("Saturação");
        Slider slider = new Slider(0.25, 1, 1);

        slider.valueChangingProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue) return;

            Color now = this.colorProperty.getCurrentColor().getColor();

            this.colorProperty.setCurrentColor(ColorAdapter.of(Color.hsb(
                    now.getHue(),
                    slider.getValue(),
                    now.getBrightness()
            )));
        });

        colorProperty.addListener((observable, oldValue, newValue) -> {
            slider.setValue(newValue.getColor().getSaturation());
        });

        VBox saturation = new VBox(labelSliderSaturation, slider);

        saturation.setMaxSize(300, 300);

        return saturation;
    }

    private VBox getBrightnesSlider() {
        Label labelSliderBrightness = new Label("Brilho");
        Slider slider = new Slider(0.25, 1, 1);

        slider.valueChangingProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue) return;
            Color now = this.colorProperty.getCurrentColor().getColor();
            this.colorProperty.setCurrentColor(ColorAdapter.of(Color.hsb(
                    now.getHue(),
                    now.getSaturation(),
                    slider.getValue()
            )));
        });

        colorProperty.addListener((observable, oldValue, newValue) -> {
            slider.setValue(newValue.getColor().getBrightness());
        });

        VBox brightness = new VBox(labelSliderBrightness, slider);

        brightness.setMaxSize(300, 300);

        return brightness;
    }

    private TextField getHexField() {
        TextField hexField = new TextField();
        hexField.setAlignment(Pos.CENTER);
        hexField.setMaxSize(100, 20);
        hexField.setText("#");

        colorProperty.addListener((event, oldValue, newValue) -> {
            hexField.setText(ColorCalculator.toHex(newValue.getColor()));
        });

        return hexField;
    }

    private Button getReadyButton() {
        Button btn = new Button("Pronto!");
        btn.setOnAction(actionEvent -> {
            if(hexField.getText().isBlank() ||
                    !hexField.getText().matches("^#[0-9A-Fa-f]{6}$") ||
                    ColorAdapter.valueOf(hexField.getText()).getColor().getSaturation() <= 0.25 ||
                    ColorAdapter.valueOf(hexField.getText()).getColor().getBrightness() <= 0.25) {
                hexField.setText("#");
                return;
            }

            this.colorProperty.setCurrentColor(ColorAdapter.valueOf(hexField.getText()));
        });

        return btn;
    }

    private Button getToggleAuxArrowsButton(Runnable onToggle) {
        Button btnToggle = new Button("Alternar setas");
        btnToggle.setOnAction(actionEvent -> onToggle.run());
        return btnToggle;
    }

}
