import javax.swing.*;
import java.awt.*;
public class Q08_SimpleNotepadSwing {
  public static void main(String[] args){SwingUtilities.invokeLater(()->{JFrame f=new JFrame("Simple Notepad");JTextArea text=new JTextArea();JButton clear=new JButton("Clear");clear.addActionListener(e->text.setText(""));f.add(new JScrollPane(text),BorderLayout.CENTER);f.add(clear,BorderLayout.SOUTH);f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setSize(500,350);f.setLocationRelativeTo(null);f.setVisible(true);});}
}
