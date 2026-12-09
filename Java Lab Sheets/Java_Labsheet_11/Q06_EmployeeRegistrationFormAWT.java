import java.awt.*;
import java.awt.event.*;
public class Q06_EmployeeRegistrationFormAWT extends Frame {
  TextField name=new TextField(),id=new TextField(),department=new TextField();
  Q06_EmployeeRegistrationFormAWT(){super("Employee Registration");setLayout(new GridLayout(4,2,8,8));add(new Label("Employee name:"));add(name);add(new Label("Employee ID:"));add(id);add(new Label("Department:"));add(department);Button save=new Button("Register");add(save);Label status=new Label(" ");add(status);save.addActionListener(e->status.setText(name.getText().isBlank()?"Enter a name":"Registered"));addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){dispose();}});setSize(360,200);setVisible(true);}
  public static void main(String[] args){new Q06_EmployeeRegistrationFormAWT();}
}
