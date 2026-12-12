package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;


class MouseEventFrame extends Frame
{
    Label l;
    public MouseEventFrame()
    {
        super("Mouse Event Demo");

        setLayout(null);

        l = new Label("            ");

        Helper h = new Helper();
        addMouseListener(h);

        l.setBounds(10,50,150,100);
        add(l);
    }

    class Helper implements MouseListener, MouseMotionListener
    {
        @Override 
        public void mouseClicked(MouseEvent e)
        {
            l.setText("Mouse Clicked");
        }
        
        public void mousePressed(MouseEvent e)
        {
            l.setText("Mouse Pressed");
        }
        
        public void mouseReleased(MouseEvent e)
        {
            l.setText("Mouse Released");
        }
        
        public void mouseEntered(MouseEvent e)
        {
            l.setText("Mouse Entered");
        }
        
        public void mouseExited(MouseEvent e)
        {
            l.setText("Mouse Exited");
        }
        
        @Override
        public void mouseMoved(MouseEvent e)
        {
            l.setText("Mouse Moved");
        }

        @Override
        public void mouseDragged(MouseEvent e)
        {
            l.setText("Mouse Dragged");
        }
    }
}

public class MouseEvent_Listeners 
{
    public static void main(String[] as)
    {
        MouseEventFrame f = new MouseEventFrame();
        f.setSize(1000,1000);
        f.setVisible(true);    
    }    
}
