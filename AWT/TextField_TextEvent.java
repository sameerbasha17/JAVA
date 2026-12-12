package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame
{
    Label l1, l2;
    TextField tf;

    public MyFrame()
    {
        super("Sameer's Application");

        setLayout(new FlowLayout());

        l1 = new Label("The text Field is empty. No Key Entered.");
        l2 = new Label("The Enter is not hit");
        tf = new TextField(20);

        Handler h = new Handler();
        tf.addActionListener(h); // writing this and overriding interface methods in Constructor is not preffered. so we use handler.
        tf.addTextListener(h);

        add(l1);
        add(tf);
        add(l2);
    }

    class Handler implements ActionListener, TextListener
    {
        @Override
        public void actionPerformed(ActionEvent e)
        {
            l2.setText(tf.getText());
        }
       
        @Override 
        public void textValueChanged(TextEvent e)
        {
            l1.setText(tf.getText());
        }
    }
}

public class TextField_TextEvent 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(1000,700);
        f.setVisible(true);    
    }
}
