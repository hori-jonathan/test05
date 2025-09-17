package prog05;

import javax.swing.JFrame;

public class FrameDisplay extends JFrame {
    int WIDTH = 450;
    int HEIGHT = 450;

    private GraphDisplay panel;

    public FrameDisplay(GeometricObject[] g) {
        setTitle("Graph Display");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel = new GraphDisplay(WIDTH, HEIGHT, g);
        add(panel);
        pack();
    }   
}