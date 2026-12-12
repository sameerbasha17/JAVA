package JAVA.AWT;

// Listbox generates ItemEvent and ActionEvents.
// Choice gener

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame
{
    List l;
    Choice c;
    TextArea ta;

    public MyFrame()
    {
        l = new List(4, true);
        c = new Choice();
        ta = new TextArea(10, 20);

        l.add("Sunday");
        l.add("Monday");
        l.add("Tuesday");
        l.add("Wednesday");
        l.add("Thursday");
        l.add("Friday");
        l.add("Saturday");

        c.add("January");
        c.add("Frebruary");
        c.add("March");
        c.add("April");

        setLayout(new FlowLayout());

        Helper h = new Helper();
        l.addItemListener(h);
        c.addItemListener(h);
        l.addActionListener(h);

        add(l);
        add(c);
        add(ta);
    }

    class Helper implements ItemListener, ActionListener
    {
        @Override 
        public void itemStateChanged(ItemEvent ie)
        {
            if(ie.getSource() == l)
            {
                ta.setText(l.getSelectedItem());
            }
            else
                ta.setText(c.getSelectedItem());
        }

        @Override
        public void actionPerformed(ActionEvent ae)
        {
            StringBuilder sb = new StringBuilder();
            String[] list = l.getSelectedItems();

            for(String items : list) sb.append(items + "\n");

            ta.setText(sb.toString());
        }
    }
}

public class Listbox_Choice 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(1400, 1000);
        f.setVisible(true);
    }
}
