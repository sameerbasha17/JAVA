package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class DemoFrame extends Frame
{
    Label l;

    public DemoFrame()
    {
        super("Window Event Demo");

        l = new Label("Initial");

        setLayout(null);
        l.setBounds(50, 100, 150, 30);

        Helper h = new Helper();
        addWindowListener(h);

        add(l);
    }

    class Helper implements WindowListener
    {
        @Override 
        public void windowOpened(WindowEvent var1)
        {
            l.setText("Window Opened");
        }

        public void windowClosing(WindowEvent var1)
        {
            l.setText("Window Closing");
            System.exit(0);
        }

        public void windowClosed(WindowEvent var1)
        {
            l.setText("Window Closed");
        }

        public void windowIconified(WindowEvent var1)
        {
            l.setText("Window Iconified");
        }

        public void windowDeiconified(WindowEvent var1)
        {
            l.setText("Window Deiconified");
        }

        public void windowActivated(WindowEvent var1)
        {
            l.setText("Window Activated");
        }

        public void windowDeactivated(WindowEvent var1)
        {
            l.setText("Window Deactivated");
        }

    }
}

public class WindowEvent_Listener
{
    public static void main(String[] as) 
    {
        DemoFrame f = new DemoFrame();
        f.setSize(500,500);
        f.setVisible(true);    
    }
}