package fractalexplorer;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class FractalPanel extends JPanel{
    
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
        
        g.setColor(Color.WHITE);
        g.fillRect(100, 100, 200, 150);

        g2d.dispose();
    }
}

   