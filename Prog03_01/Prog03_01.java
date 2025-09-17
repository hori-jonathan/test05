import java.awt.Color;
import javax.swing.*;

/**
 * Tests the GeometricObject and Point classes.
 * 
 * @author Antonio Hernandez
 */
public class Prog03_01
{
    public static void main(String[] args)
    {
        new Prog03_01();
    }
    
    public Prog03_01()
    {
        //set point features
        Point p = new Point(50, 150);
        p.setInteriorColor(Color.BLUE);
        
        //set frame and pass object to be displayed
        FrameDisplay frame = new FrameDisplay(p);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
        frame.repaint();
        delay(1000);
        p.setInteriorColor(Color.RED);
        
        //Continuously painting point at different locations
        for(int i = 1; i<=16; i++)
        {
            delay(400);
            
            p.setX(p.getX()+20);
            if (i%2 == 0) p.setY(p.getY()+30);
            else p.setY(p.getY()-30);
            
            System.out.println(p);

            frame.repaint();
        }
        
        p.setInteriorColor(Color.BLUE);
        frame.repaint();
    }
    
    /**
     * Method that makes the thread that it's called from to pause.
     *
     * @param ms milliseconds the thread will pause
     */
    public void delay(int ms)
    {
        try
        {
            Thread.sleep(ms);
        } catch (InterruptedException e) { }
    }    
}
