package JAVA.Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class JMyFrame extends JFrame implements ActionListener
{
    JTextField tf;
    JButton b;
    int count = 0;

    public JMyFrame()
    {
        super("First App using Swing");

        tf = new JTextField("0", 20);
        b = new JButton("Click");

        add(tf);
        add(b);

        b.addActionListener(this);

        setLayout(new FlowLayout());

        getRootPane().setDefaultButton(b);

        b.setIcon(new ImageIcon("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java\\swing\\click.jpg"));
        b.setToolTipText("Click Button");
    }

    @Override
    public void actionPerformed(ActionEvent ae)
    {
        count++;
        tf.setText(String.valueOf(count));
    }
}

public class FirstApp 
{
    public static void main(String[] as) 
    {
        JMyFrame f = new JMyFrame();
        f.setSize(600,600); 
        f.setVisible(true);   
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
