package JAVA.AWT;

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame implements ItemListener
{
    Label l;
    Checkbox c1;
    Checkbox c2;
    Checkbox c3;
    CheckboxGroup cbg;

    public MyFrame() 
    {
        super("Check Box Demo");

        setLayout(new FlowLayout());

        cbg = new CheckboxGroup();

        l = new Label("NO Checkbox Selected.");
        c1 = new Checkbox("Java",true,cbg);
        c2 = new Checkbox("C",false,cbg);
        c3 = new Checkbox("Cobol",false,cbg);
        c1.addItemListener(this);
        c2.addItemListener(this);
        c3.addItemListener(this);
        
        add(l);
        add(c1);
        add(c2);
        add(c3);
    }

    public void itemStateChanged(ItemEvent e)
    {
        StringBuilder sb = new StringBuilder();

        if(c1.getState()) sb.append(" " + c1.getLabel());
        if(c2.getState()) sb.append(" " + c2.getLabel());
        if(c3.getState()) sb.append(" " + c3.getLabel());
        if(sb.isEmpty()) sb.append("No Item is Selected.");

        l.setText(sb.toString());
    }
}

public class CheckBox_Radio_ItemEvent 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700,400);
        f.setVisible(true);    
    }
}
