package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame implements Runnable
{
    int x = 100, y = 100, tx = 1, ty = 1;
    int x2 = 600, y2 = 70, tx2 = 1, ty2 = 1;

    public MyFrame()
    {
        super("Animation Demo");

        Thread th = new Thread(this);
        th.start();

        addWindowListener(new WindowAdapter()
        {
            @Override 
            public void windowClosing(WindowEvent we)
            {
                System.exit(0);
            }
        });
    }

    public void paint(Graphics g)
    {
        g.setColor(Color.blue);
        g.fillOval(x, y, 50, 50);

        g.setColor(Color.pink);
        g.fillOval(x2, y2, 50, 50);
    }

    @Override 
    public void run()
    {
        while(true)
        {
            x += tx;
            y += ty;
            x2 += tx2;
            y2 += ty2;

            if(x < 0 || x > 650)
                tx *= -1;
            if(y < 27 || y > 450)
                ty *= -1;

            if(x2 < 0 || x2 > 650)
                tx2 *= -1;
            if(y2 < 27 || y2 > 450)
                ty2 *= -1;

            repaint();
            try{ Thread.sleep(5); } catch(Exception e){ System.out.println("Exception Raised");}
        }
    }
}


public class AnimationDemo 
{
    public static void main(String[] youMe) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700,500);
        f.setVisible(true);
    }    
}
