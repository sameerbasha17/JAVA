package JAVA.Swing;

import java.awt.*;
import javax.swing.*;
import java.text.*;
import javax.swing.text.*;

class JFrame1 extends JFrame
{
    public JFrame1()
    {
        TextField tf1 = new TextField(20);
        tf1.setText("HI");

        NumberFormat nf = NumberFormat.getInstance();
        NumberFormatter nft = new NumberFormatter(nf);
        nft.setMaximum(100000);
        nft.setAllowsInvalid(false);
        JFormattedTextField tf2 = new JFormattedTextField(nft);
        tf2.setColumns(20);

        add(tf1);
        add(tf2);

        setLayout(new FlowLayout());
    }
}

public class FormattedTextFieldDemo 
{
    public static void main(String[] as) 
    {
        JFrame1 f = new JFrame1();
        f.setSize(600,600); 
        f.setVisible(true);   
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
