package JAVA.Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Frame3 extends JFrame
{
    JTextField tf;
    JCheckBox c1, c2;
    JRadioButton r1, r2;

    public Frame3()
    {
        super("Checkbox and Radio button Demo using Swing");

        setLayout(new FlowLayout());

        tf = new JTextField(20);
        //tf.setBounds(100, 50, 100, 30);
        
        c1 = new JCheckBox("Bold");
        c1.setMnemonic(KeyEvent.VK_B);
        c2 = new JCheckBox("Italic");
        c2.setMnemonic('I'); // use only single codes not ""

        ButtonGroup bg = new ButtonGroup();
        r1 = new JRadioButton("LowerCase");
        r2 = new JRadioButton("UpperCase");

        bg.add(r1);
        bg.add(r2);

        Helper h = new Helper();
        c1.addActionListener(h);
        c2.addActionListener(h);
        r1.addActionListener(h);
        r2.addActionListener(h);


        add(tf);
        add(c1);
        add(c2);
        add(r1);
        add(r2);
    }

    class Helper implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent ae)
        {
            switch(ae.getActionCommand())
            {
                case "LowerCase" : tf.setText(tf.getText().toLowerCase());
                                    break;
                case "UpperCase" : tf.setText(tf.getText().toUpperCase());
            }

            int a = 0, b = 0;
            if(c1.isSelected()) a = Font.BOLD;
            if(c2.isSelected()) b = Font.ITALIC;

            Font f = new Font("Arial", a|b, 20);
            tf.setFont(f);
        }
    }
}

public class JCheckbox_RadioButton 
{
    public static void main(String[] as) 
    {
        Frame3 f = new Frame3();
        f.setSize(700,700);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }
}
