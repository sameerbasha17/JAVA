package JAVA.Swing;

import javax.swing.*;
import java.awt.event.*;

class MyInternalFrame extends JInternalFrame
{
    JTextArea ta;
    JScrollPane sp;
    static int count = 0;
    
    public MyInternalFrame()
    {
        super("Document " + (++count), true, true, true, true);

        ta = new JTextArea();
        sp = new JScrollPane(ta);
        add(sp);

        JMenuBar mb = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem save = new JMenuItem("Save");

        file.add(save);
        mb.add(file);
        setJMenuBar(mb);

        setSize(300, 300);
        setVisible(true);
        setLocation(50, 50);
    }
}

class Frame5 extends JFrame
{
    JDesktopPane dp;
    public Frame5()
    {
        super("Internal Frame Demo");

        dp = new JDesktopPane();
        setContentPane(dp);

        JMenuBar mb = new JMenuBar();
        JMenu newiteam = new JMenu("New");
        JMenuItem create = new JMenuItem("create");

        newiteam.add(create);
        mb.add(newiteam);
        setJMenuBar(mb);

        create.addActionListener((ActionEvent ae) -> 
        {
            MyInternalFrame mif = new MyInternalFrame();
            dp.add(mif);
        }
    );

    }
}

public class InternalFrameDemo 
{
    public static void main(String[] as) 
    {
        Frame5 f = new Frame5();
        f.setSize(600, 600);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
    }
}
