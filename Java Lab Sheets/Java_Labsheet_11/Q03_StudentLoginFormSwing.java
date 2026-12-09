import javax.swing.*;
import java.awt.*;
public class Q03_StudentLoginFormSwing {
  public static void main(String[] args){SwingUtilities.invokeLater(()->{JFrame f=new JFrame("Student Login");JTextField user=new JTextField();JPasswordField pass=new JPasswordField();JButton login=new JButton("Login");JLabel status=new JLabel(" ");f.setLayout(new GridLayout(4,2,8,8));f.add(new JLabel("Username:"));f.add(user);f.add(new JLabel("Password:"));f.add(pass);f.add(login);f.add(status);login.addActionListener(e->status.setText(user.getText().isBlank()?"Enter username":"Login submitted"));f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setSize(350,180);f.setLocationRelativeTo(null);f.setVisible(true);});}
}
