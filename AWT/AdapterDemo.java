package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame
{
    public MyFrame()
    {
        super("Sameer's APP");

        addWindowListener(new WindowAdapter() {
            @Override 
            public void windowClosing(WindowEvent we)
            {
                System.exit(0);
            }
        });
    }
}

public class AdapterDemo
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700,500);
        f.setVisible(true);    
    }
}

/*
Notes: 
======
Adapter are the classes which provides no body concrete methods but atleast one method should be overrided. The classes should be extended but not implemented.

*/