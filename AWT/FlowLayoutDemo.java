package JAVA.AWT;

import java.awt.*;

class MyFrame extends Frame
{
    Button b1,b2,b3,b4,b5,b6;
    public MyFrame()
    {
        super("Sameer's Application");

        // setLayout(new FlowLayout());
        FlowLayout fl = new FlowLayout();
        setLayout(fl);

        b1 = new Button("B1");
        b2 = new Button("B2");
        b3 = new Button("B3");
        b4 = new Button("B4");
        b5 = new Button("B5");
        b6 = new Button("B6");

        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(b6);

        fl.setAlignment(FlowLayout.RIGHT); // By default the flowlayout alignment is CENTER.
    }
}

public class FlowLayoutDemo 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700, 700);
        f.setVisible(true);
    }    
}
