import javax.swing.*;
import java.awt.*;
public class Q05_CourseSelectionFormSwing {
  public static void main(String[] args){SwingUtilities.invokeLater(()->{JFrame f=new JFrame("Course Selection");JCheckBox java=new JCheckBox("Java"),web=new JCheckBox("Web Technology"),db=new JCheckBox("Database Systems");JButton submit=new JButton("Submit");JLabel result=new JLabel("Select one or more courses");f.setLayout(new GridLayout(5,1));f.add(java);f.add(web);f.add(db);f.add(submit);f.add(result);submit.addActionListener(e->{String s="Selected: ";if(java.isSelected())s+="Java ";if(web.isSelected())s+="Web Technology ";if(db.isSelected())s+="Database Systems ";result.setText(s.equals("Selected: ")?"Select a course first":s);});f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setSize(320,220);f.setLocationRelativeTo(null);f.setVisible(true);});}
}
