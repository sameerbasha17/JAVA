package JAVA.AWT;

import java.awt.*;

public class FirstAPP
{
    public static void main(String[] as) 
    {
        Frame f = new Frame("Sameer's First APP");
        f.setLayout(new FlowLayout());

        Label lb = new Label("Name");
        TextField tf = new TextField(17);
        Button b = new Button("oK");

        f.add(lb);
        f.add(tf);
        f.add(b);

        f.setSize(600,600);
        f.setVisible(true);
    }
}