package JAVA.AWT;

import java.awt.*;

class MyFrame extends Frame
{
    Label l;
    TextField tf;
    Button b;

    public MyFrame()
    {
        super("Sameer's APP");

        l = new Label("Name");
        tf = new TextField(9);
        b = new Button("OK");

        setLayout(new FlowLayout());

        add(l);
        add(tf);
        add(b);
    }
}

public class Demo2 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700,500);
        f.setVisible(true);    
    }
}
