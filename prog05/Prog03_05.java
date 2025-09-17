package prog05;

import java.awt.*;
import javax.swing.*;

public class Prog03_05 {
    public static void main(String[] args) {
        new Prog03_05();
    }
    public Prog03_05() {
        GeometricObject[] g = new GeometricObject[3];
        Point p1 = new Point(200,100);
        p1.setInteriorColor((Color.RED));
        Point p2 = new Point(200, 150);
        p2.setInteriorColor((Color.YELLOW));
        Point p3 = new Point(200, 200);
        p3.setInteriorColor((Color.GREEN));
        g[0] = p1;
        g[1] = p2;
        g[2] = p3;

        FrameDisplay frame = new FrameDisplay(g);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        delay(500);
        Vector v = new Vector(p1.getX(),p1.getY());
        while (true)
        {
            System.out.println(p1.getX() + ", " + p1.getY());
            System.out.println(p3.getX() + ", " + p3.getY());
            delay(5);
            p1.translate(v.neg());
            p1.rotate(1);
            p1.translate(v);

            p3.translate(v.neg());
            p3.rotate(1);
            p3.translate(v);

            frame.repaint();
        }
    }
    public void delay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
