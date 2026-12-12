package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame
{
    TextArea ta;
    Label l;
    TextField tf;
    Button b;

    public MyFrame()
    {
        super("Button Demo");
        setLayout(new FlowLayout());

        ta = new TextArea(10,20);
        l = new Label("The Label is Empty");
        b = new Button("Click");
        tf = new TextField(21);

        Handler h = new Handler();
        b.addActionListener(h);

        add(ta);
        add(l);
        add(tf);
        add(b);
    }
    
    class Handler implements ActionListener
    {
        @Override 
        public void actionPerformed(ActionEvent e)
        {
            //l.setText(ta.getText());
            //ta.append(tf.getText());
            //ta.insert(tf.getText(), ta.getCaretPosition());
            l.setText(ta.getSelectedText());
        }
    }
}


public class TextAreaDemo
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        
        f.setSize(1200,900);
        f.setVisible(true);
    }
}
