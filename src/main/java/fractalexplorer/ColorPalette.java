package fractalexplorer;

import java.awt.Color;

public class ColorPalette {

    public enum PaletteType {
        CLASSIC,
        FIRE,
        OCEAN
    }

    private PaletteType currentPalette = PaletteType.CLASSIC;

    public Color getColor(int iterations, int maxIterations) {

        if (iterations == maxIterations) {
            return Color.BLACK;
        }

        float hue = (float) iterations / maxIterations;

        switch (currentPalette) {

            case CLASSIC:
                return Color.getHSBColor(hue, 0.85f, 1.0f);

            case FIRE:
                return Color.getHSBColor(
                    hue * 0.12f,
                    1.0f,
                    1.0f
                );

            case OCEAN:
                return Color.getHSBColor(
                    0.5f + hue * 0.15f,
                    0.9f,
                    1.0f
                );

            default:
                return Color.BLACK;
        }
    }

    public void setPalette(PaletteType palette) {
        if (palette != null) {
            this.currentPalette = palette;
        }
    }
}