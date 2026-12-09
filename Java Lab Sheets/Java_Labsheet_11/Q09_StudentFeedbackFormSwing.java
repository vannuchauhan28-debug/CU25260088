import javax.swing.*;
import java.awt.*;
public class Q09_StudentFeedbackFormSwing {
  public static void main(String[] args){SwingUtilities.invokeLater(()->{JFrame f=new JFrame("Student Feedback");JTextField name=new JTextField();JComboBox<String> rating=new JComboBox<>(new String[]{"Excellent","Good","Average","Needs improvement"});JTextArea comments=new JTextArea(4,20);JButton submit=new JButton("Submit Feedback");JLabel status=new JLabel(" ");f.setLayout(new GridLayout(5,2,8,8));f.add(new JLabel("Name:"));f.add(name);f.add(new JLabel("Rating:"));f.add(rating);f.add(new JLabel("Comments:"));f.add(new JScrollPane(comments));f.add(submit);f.add(status);submit.addActionListener(e->status.setText("Thank you for your feedback, "+name.getText()));f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setSize(450,280);f.setLocationRelativeTo(null);f.setVisible(true);});}
}
