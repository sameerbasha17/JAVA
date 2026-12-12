package JAVA.AWT;

import java.awt.*;

class MyFrame extends Frame
{
    Button b1,b2,b3,b4,b5,b6;
    public MyFrame()
    {
        super("Sameer's Application");

        GridBagLayout gbl = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        setLayout(gbl);

        b1 = new Button("B1");
        b2 = new Button("B2");
        b3 = new Button("B3");
        b4 = new Button("B4");
        b5 = new Button("B5");
        b6 = new Button("B6");
        
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(b1, gbc);

        gbc.gridx = 2;
        gbc.gridy = 2;
        add(b2, gbc);

        gbc.gridx = 3;
        gbc.gridy = 3;
        add(b3, gbc);

        gbc.gridx = 4;
        gbc.gridy = 4;
        add(b4, gbc);

        gbc.gridx = 5;
        gbc.gridy = 5;
        add(b5, gbc);

        gbc.gridx = 6;
        gbc.gridy = 6;
        add(b6, gbc);


    }
}

public class GridBagLayoutDemo 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700, 700);
        f.setVisible(true);
    }    
}
