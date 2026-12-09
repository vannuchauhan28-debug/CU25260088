import java.awt.*;
import java.awt.event.*;
public class Q01_StudentRegistrationFormAWT extends Frame {
  TextField name=new TextField(20), roll=new TextField(20);
  public Q01_StudentRegistrationFormAWT(){super("Student Registration");setLayout(new GridLayout(4,2,8,8));add(new Label("Name:"));add(name);add(new Label("Roll number:"));add(roll);Button submit=new Button("Submit");add(submit);submit.addActionListener(e->new DialogMessage(this,"Registered: "+name.getText()+" ("+roll.getText()+")"));addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){dispose();}});setSize(350,180);setVisible(true);}
  public static void main(String[] args){new Q01_StudentRegistrationFormAWT();}
  static class DialogMessage { DialogMessage(Frame f,String s){Dialog d=new Dialog(f,"Status",true);d.add(new Label(s));d.setSize(300,100);d.setLocationRelativeTo(f);d.setVisible(true);} }
}
