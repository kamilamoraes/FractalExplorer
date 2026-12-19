package fractalexplorer;

import java.awt.Color;

public class ColorPalette {

    public Color getColor(int iterations, int maxIterations) {

        if (iterations == maxIterations) {
            return Color.BLACK;
        }

        float hue = (float) iterations / maxIterations;

        return Color.getHSBColor(hue, 0.85f, 1.0f);
    }
}