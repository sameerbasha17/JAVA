package JAVA.AWT;
import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame
{
    MenuItem open, save, close, closeAll;
    Menu file, sub;
    CheckboxMenuItem autosave;

    TextField tf;

    public MyFrame()
    {
        super("Menu Demo Application");

        open = new MenuItem("Open");
        save = new MenuItem("Save");
        close = new MenuItem("Close");
        closeAll = new MenuItem("Close All");
        autosave = new CheckboxMenuItem("Auto Save");

        sub = new Menu("Close");
        sub.add(close);
        sub.add(closeAll);

        file = new Menu("File");
        file.add(open);
        file.add(save);
        file.add(sub);
        file.add(autosave);

        MenuBar mb = new MenuBar();
        mb.add(file);

        setMenuBar(mb);

        addWindowListener(new WindowAdapter() {
            @Override 
            public void windowClosing(WindowEvent we)
            {
                System.exit(0);
            }
        });

        tf = new TextField(20);

        open.addActionListener((ActionEvent ae)-> tf.setText("Opened"));
        close.addActionListener((ActionEvent ae)-> tf.setText("Closed"));
        closeAll.addActionListener((ActionEvent ae)-> tf.setText("Closed All"));
        save.addActionListener((ActionEvent ae)-> tf.setText("Saved"));

        autosave.addItemListener((ItemEvent ae)-> 
        {
            if(autosave.getState())
            {
                tf.setText("AutoSave ON");
            }
            else
            {
                tf.setText("AutoSave OFF");
            }
        }
        );

        setLayout(new FlowLayout());
        add(tf);
    }

}

public class MenuDemo 
{
    public static void main(String[] as) 
    {
        MyFrame f = new MyFrame();
        f.setSize(700, 500);
        f.setVisible(true);    
    }
}
