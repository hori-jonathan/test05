package prog05;

import java.awt.Dimension;
import javax.swing.JPanel;
import java.awt.Graphics;

public class GraphDisplay extends JPanel{
    Point p;
    public GraphDisplay(int frameWidth, int frameHeight, Point p) {
        this.p = p;
        Dimension d = new Dimension(frameWidth, frameHeight);
        setPreferredSize(d);
    }
    GeometricObject[] gArray;
    public GraphDisplay(int frameWidth, int frameHeight, GeometricObject[] g) { 
       this.gArray = g;
       Dimension d= new Dimension(frameWidth, frameHeight);
       setPreferredSize(d);
    }
    public void paint(Graphics g) {
        super.paint(g);
        for (GeometricObject e:gArray){
            e.draw(g);
        }
    }

}
