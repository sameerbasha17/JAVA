package JAVA.AWT;

import java.awt.*;
import java.awt.event.ActionListener;

class MyFrame extends Frame implements ActionListener
{
    Label l;
    Button b;
    int count = 0;

    public MyFrame()
    {
        super("Button Demo");
        setLayout(new FlowLayout());

        l = new Label("   " + count);
        b = new Button("Increment");
        b.addActionListener(this);

        add(l);
        add(b);
    }
    public void actionPerformed(ActionEvent e)
    {
        count++;
        l.setText("   " + count);
    }
}


public class ButtonDemo 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        
        f.setSize(500,400);
        f.setVisible(true);
    }
}
