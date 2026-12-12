package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;
import java.util.Date;

class MyFrame extends Frame 
{
    Label l1, l2, l3, l4;

    public MyFrame()
    {
        super("Hp's Application");

        l1 = new Label("                   ");
        l2 = new Label("                   ");
        l3 = new Label("                   ");
        l4 = new Label("                   ");

        Helper h = new Helper();
        addKeyListener(h); // adding key listener to Frame i.e: container.

        setLayout(null);
        l1.setBounds(10, 40, 100, 20);
        l2.setBounds(10, 70, 100, 20);
        l3.setBounds(10, 100, 300, 20);
        l4.setBounds(10, 130, 100, 20);

        add(l1);
        add(l2);
        add(l3);
        add(l4);
    }

    class Helper implements KeyListener
    {
        @Override 
        public void keyPressed(KeyEvent ke)
        {
            l1.setText("Key Pressed");
        }

        @Override 
        public void keyTyped(KeyEvent ke)
        {
            l2.setText("Key Typed");
            l3.setText(String.valueOf(new Date(ke.getWhen())));
        }

        @Override 
        public void keyReleased(KeyEvent ke)
        {
            l4.setText("Key Released");
            l3.setText("");
            l2.setText("");
            l1.setText("");
        }
    }
}

public class KeyEvent_KeyListener 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        
        f.setSize(1200,900);
        f.setVisible(true);
    }    
}
