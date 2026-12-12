package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame
{

    TextField tf1;
    TextField tf2;
    TextField tf3;

    Button b1;
    Button b2;
    Button b3;

    Panel cp, mainP, p1, p2;

    CardLayout cl;

    Checkbox r1, r2;

    public MyFrame()
    {
        super("Sameer's APP");

        CheckboxGroup cbg = new CheckboxGroup();
        r1 = new Checkbox("A", true, cbg);
        r2 = new Checkbox("S", false, cbg);

        cp = new Panel();
        cp.add(r1);
        cp.add(r2);

        add(cp, BorderLayout.NORTH);

        mainP = new Panel();
        tf1 = new TextField(20);
        tf2 = new TextField("HELLO");
        tf3 = new TextField();

        p1 = new Panel();
        p1.add(tf1);
        p1.add(tf2);
        p1.add(tf3);


        cl = new CardLayout();
        mainP.setLayout(cl);
        mainP.add("ONE", p1);

        p2 = new Panel();
        b1 = new Button("B1");
        b2 = new Button("B2");
        b3 = new Button("SA");

        p2.add(b1);
        p2.add(b2);
        p2.add(b3);

        mainP.add("TWO", p2);

        Helper h = new Helper();
        r1.addItemListener(h);
        r2.addItemListener(h);

        addWindowListener(h);
        add(mainP, BorderLayout.CENTER);
    
    }

    class Helper implements ItemListener, WindowListener
    {
        @Override 
        public void itemStateChanged(ItemEvent ie)
        {
            if(r1.getState())
            {
                cl.first(mainP);
            }
            else cl.last(mainP);
        }

    
   public void windowOpened(WindowEvent var1){};
   public void windowClosing(WindowEvent var1)
    {
        System.exit(0); 
    }
   public void windowClosed(WindowEvent var1){};
   public void windowIconified(WindowEvent var1){};
   public void windowDeiconified(WindowEvent var1){};
   public void windowActivated(WindowEvent var1){};
   public void windowDeactivated(WindowEvent var1){};

    }
}

public class CardLayoutDemo
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700,500);
        f.setVisible(true);    
    }
}
