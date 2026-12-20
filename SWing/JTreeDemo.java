package JAVA.Swing;

import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class JMyFrame extends JFrame 
{
    JTree tree;
    JLabel label;
    public JMyFrame()
    {
        super("JTree Demo");

        DefaultMutableTreeNode root = new DefaultMutableTreeNode("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java");
        File f = new File("C:\\Users\\Sameer\\OneDrive\\Desktop\\Courses\\java\\java");
        
        for(File x : f.listFiles())
        {
            if(x.isDirectory())
            {
                DefaultMutableTreeNode temp = new DefaultMutableTreeNode(x.getName());
                for(File y : x.listFiles())
                {
                    temp.add(new DefaultMutableTreeNode(y.getName()));
                }
                root.add(temp);
            }
            else root.add(new DefaultMutableTreeNode(x.getName()));
        }

        tree = new JTree(root);
        tree.addTreeSelectionListener((TreeSelectionEvent tse) -> label.setText(tse.getPath().toString()));
        JScrollPane sp = new JScrollPane(tree);
        add(sp, BorderLayout.CENTER);

        label = new JLabel("No item is selected");
        add(label, BorderLayout.SOUTH);
    }

}

public class JTreeDemo
{
    public static void main(String[] as) 
    {
        JMyFrame f = new JMyFrame();
        f.setSize(600,600); 
        f.setVisible(true);   
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
