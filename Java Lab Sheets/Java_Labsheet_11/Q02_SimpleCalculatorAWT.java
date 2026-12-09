import java.awt.*;
import java.awt.event.*;
public class Q02_SimpleCalculatorAWT extends Frame implements ActionListener {
  TextField a=new TextField(8),b=new TextField(8),result=new TextField(12); Choice op=new Choice();
  Q02_SimpleCalculatorAWT(){super("Simple Calculator");setLayout(new FlowLayout());op.add("+");op.add("-");op.add("*");op.add("/");add(a);add(op);add(b);Button calc=new Button("Calculate");calc.addActionListener(this);add(calc);result.setEditable(false);add(result);addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){dispose();}});setSize(350,120);setVisible(true);}
  public void actionPerformed(ActionEvent e){try{double x=Double.parseDouble(a.getText()),y=Double.parseDouble(b.getText());switch(op.getSelectedItem()){case "+":result.setText(""+(x+y));break;case "-":result.setText(""+(x-y));break;case "*":result.setText(""+(x*y));break;case "/":result.setText(y==0?"Cannot divide by zero":""+(x/y));}}catch(NumberFormatException ex){result.setText("Enter valid numbers");}}
  public static void main(String[] args){new Q02_SimpleCalculatorAWT();}
}
