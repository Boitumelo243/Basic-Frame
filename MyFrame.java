
package za.ac.tut.ui;

import java.awt.Color;
import javax.swing.JFrame;


public class MyFrame extends JFrame{

    public MyFrame() {
        
        setTitle("My first GUI");
        setSize(300, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(true);
        setForeground(Color.BLACK);
        setVisible(true);
    }
    
    
}
