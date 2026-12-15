package fractalexplorer;

import javax.swing.JFrame;

public class FractalExplorer {

    public FractalExplorer() {
        JFrame frame = new JFrame("Fractal Explorer");

        FractalPanel panel = new FractalPanel();
        frame.add(panel);
        
        frame.setSize(1000, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
    
}
