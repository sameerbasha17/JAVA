package JAVA.AWT;

import java.awt.*;

class MyFrame extends Frame
{
    Button b1, b2, b3, b4, b5, b6;

    public MyFrame()
    {
        super("AWT Application");

        // By default the layout is Border Layout

        b1 = new Button("B1");
        b2 = new Button("B2");
        b3 = new Button("B3");
        b4 = new Button("B4");
        b5 = new Button("B5");
        b6 = new Button("B6");

        add(b1, BorderLayout.CENTER);
        add(b2, BorderLayout.EAST);
        add(b3, BorderLayout.WEST);
        add(b4, BorderLayout.NORTH);
        add(b5, BorderLayout.SOUTH);
        //add(b6);

        Panel p = new Panel(); // Default layout for panel is Flow Layout.
        p.setLayout(new GridLayout(4,1));
        p.add(new Button("P-B1"));
        p.add(new Button("P-B2"));
        p.add(new Button("P-B3"));
        p.add(new Button("P-B4"));
        add(p, BorderLayout.EAST);

    }
}

public class BorderLayoutDemo 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700, 700);
        f.setVisible(true);
    }
}
