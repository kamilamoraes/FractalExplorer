package fractalexplorer;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class FractalPanel extends JPanel{

    private final Mandelbrot mandelbrot = new Mandelbrot();
    private final CoordinateMapper mapper = new CoordinateMapper();
    
    public FractalPanel() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();

        g2d.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );
        
        int width = getWidth();
        int height = getHeight();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {

                double real = mapper.mapX(x, width);
                double imaginary = mapper.mapY(y, height);

                ComplexNumber c = new ComplexNumber(real, imaginary);

                int iterations = mandelbrot.calculateIterations(c);

                if (iterations == 100) {
                    g2d.setColor(Color.BLACK);
                } else {
                    g2d.setColor(Color.WHITE);
                }

                g2d.fillRect(x, y, 1, 1);

            }
        }

        g2d.dispose();
    }
}

   