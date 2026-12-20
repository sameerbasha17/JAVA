package JAVA.Swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

class JMyFrame extends JFrame implements ListSelectionListener
{
    JList list;
    JLabel label;

    public JMyFrame()
    {
        String[] arr = {"Blue", "Pink", "Black"};
        list = new JList<>(arr);

        JScrollPane p1 = new JScrollPane(list);

        label = new JLabel(" ");
        label.setOpaque(true);
        label.setBackground(Color.blue);

        list.addListSelectionListener(this);

        JScrollPane p2 = new JScrollPane(label);

        JSplitPane jsp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, p1, p2);
        jsp.setDividerLocation(250);

        add(jsp);        
    }

    @Override
    public void valueChanged(ListSelectionEvent e)
    {
        String str = (String) list.getSelectedValue();

        switch(str)
        {
            case "Blue" : label.setBackground(Color.blue);
            break;
            case "Pink" : label.setBackground(Color.pink);
            break;
            case "Black" : label.setBackground(Color.black);
            break;
        }
    }
    
}

public class SplitPane_TabbedPane
{
    public static void main(String[] as) 
    {
        JMyFrame f = new JMyFrame();
        f.setSize(600,600); 
        f.setVisible(true);   
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
