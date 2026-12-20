package JAVA.Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

class JMyFrame extends JFrame implements ActionListener
{
    JTextField tf;
    JButton b;
    int count = 0;

    public JMyFrame()
    {
        super("Border Demo");

        tf = new JTextField("0", 20);
        b = new JButton("Click");

        JPanel p = new JPanel();

        p.add(tf);
        p.add(b);

        b.addActionListener(this);

        setLayout(new FlowLayout());

        getRootPane().setDefaultButton(b);


        add(p);
        //Border b = BorderFactory.createLineBorder(Color.blue, 2);
        Border b = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLUE), "Title");
        p.setBorder(b);

    }

    @Override
    public void actionPerformed(ActionEvent ae)
    {
        count++;
        tf.setText(String.valueOf(count));
    }
}

public class BorderDemo
{
    public static void main(String[] as) 
    {
        JMyFrame f = new JMyFrame();
        f.setSize(600,600); 
        f.setVisible(true);   
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
