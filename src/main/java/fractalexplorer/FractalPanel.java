package fractalexplorer;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class FractalPanel extends JPanel{
    
    public FractalPanel() {
        setBackground(Color.BLACK);
    }

     @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        g.setColor(Color.WHITE);
        g.fillRect(100, 100, 200, 150);
    }
}

   