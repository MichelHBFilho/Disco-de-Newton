# Newton's Color Wheel

An interactive JavaFX application for exploring color theory through Newton's color wheel. Select any hue on the wheel and instantly visualize its complementary, analogous, and triadic color relationships.

---

## Features

- **Interactive color wheel** — click anywhere on the wheel to select a hue, with a smooth animated arrow following your selection
- **Color harmony display** — automatically computes and displays six related colors: complementary, two analogous, and two triadic
- **Saturation & brightness sliders** — adjust the intensity and lightness of the selected color in real time; the wheel re-renders accordingly
- **Hex input** — type any valid hex code (e.g. `#FF5733`) and press *Pronto!* to jump directly to that color
- **Toggle auxiliary arrows** — show or hide the secondary arrows that point to harmony colors on the wheel
- **Clickable color swatches** — click any of the six derived color rectangles to make it the active color

---

## Screenshots

![Screenshot da aplicação](https://i.imgur.com/tTPfe5v.png)

---

## Requirements

- Java 25 or later
- JavaFX

## Project Structure

```
src/main/java/com/michelfilho/discodenewton/
│
├── Launcher.java              # Entry point — launches the JavaFX application
├── NewtonWheel.java           # Main Application class; assembles the root layout
│
├── WheelPane.java             # The Newton color wheel with animated arrows
├── ColorRectanglePane.java    # Row of color swatches (main + 5 derived colors)
├── ColorRectangle.java        # Individual color swatch with hex label
├── ControlsPane.java          # Sliders, hex text field, and action buttons
│
├── ColorProperty.java         # JavaFX observable property wrapping ColorAdapter
├── ColorAdapter.java          # Wraps a Color and pre-computes its harmonies
└── ColorCalculator.java       # Pure utility methods for color harmony math
```

---

## Architecture

The app uses a single shared `ColorProperty` (a `SimpleObjectProperty<ColorAdapter>`) as the source of truth. All three panes — the wheel, the swatches, and the controls — observe this property and react to changes independently, keeping the UI in sync without tight coupling between components.

```
ColorProperty (shared state)
    ├── WheelPane         → animates arrow, re-renders wheel saturation/brightness
    ├── ColorRectanglePane → updates all six color swatches
    └── ControlsPane      → syncs sliders and hex field
```

Color harmony calculations live entirely in `ColorCalculator`, which works in HSB (Hue, Saturation, Brightness) color space:

| Harmony       | Formula                    |
|---------------|----------------------------|
| Complementary | Hue + 180°                 |
| Analogous     | Hue ± 30°                  |
| Triadic       | Hue + 120° and Hue − 120°  |

---

## Usage Notes

- The hex input field validates that the value matches `#RRGGBB` format and that the resulting color has saturation and brightness both above `0.25`. Colors too dark or too desaturated are rejected to keep the wheel experience meaningful.
- Clicking a derived color swatch makes it the new active color, which re-triggers all harmony calculations from that new base.
