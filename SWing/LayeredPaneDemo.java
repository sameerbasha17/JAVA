package JAVA.Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;


class Frame4 extends JFrame implements ActionListener
{
    JRadioButton r1, r2, r3;
    JPanel p;
    JLayeredPane lp;
    JLabel l1, l2, l3, l4;

    @SuppressWarnings("deprecation")
    public Frame4()
    {
        super("Layered Pane Demo");

        r1 = new JRadioButton("Blue");
        r2 = new JRadioButton("Green");
        r3 = new JRadioButton("Pink");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        p = new JPanel();
        p.add(r1);
        p.add(r2);
        p.add(r3);

        add(p, BorderLayout.NORTH);

        l1 = new JLabel("Blue");
        l1.setBounds(50, 50, 300, 300);
        l2 = new JLabel("Green");
        l2.setBounds(100, 100, 300, 300);
        l3 = new JLabel("Pink");
        l3.setBounds(150, 150, 300, 300);

        l1.setBackground(Color.BLUE);
        l2.setBackground(Color.green);
        l3.setBackground(Color.PINK);
        l1.setOpaque(true);
        l2.setOpaque(true);
        l3.setOpaque(true);

        lp = new JLayeredPane();
        lp.add(l1, new Integer(0));
        lp.add(l2, new Integer(1));
        lp.add(l3, new Integer(2));

        l4 = new JLabel("Black");
        l4.setBounds(500, 500, 100, 100);
        l4.setBackground(Color.black);
        l4.setOpaque(true);
        lp.add(l4, new Integer(3));

        add(lp);

        r1.addActionListener(this);
        r2.addActionListener(this);
        r3.addActionListener(this);

        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent me)
            {
                l4.setLocation(me.getX(), me.getY());
            }
        });


    }

    @Override
    public void actionPerformed(ActionEvent ae)
    {
        if(r1.isSelected())
            lp.setLayer(l4, 1);
        if(r2.isSelected())
            lp.setLayer(l4, 2);
        if(r3.isSelected())
            lp.setLayer(l4, 3);
            
    }
}

public class LayeredPaneDemo 
{
    public static void main(String[] as) 
    {
        Frame4 f = new Frame4();
        f.setSize(700, 700);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }   
}
