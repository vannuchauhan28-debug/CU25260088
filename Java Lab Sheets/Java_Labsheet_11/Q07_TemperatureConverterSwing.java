import javax.swing.*;
import java.awt.*;
public class Q07_TemperatureConverterSwing {
  public static void main(String[] args){SwingUtilities.invokeLater(()->{JFrame f=new JFrame("Temperature Converter");JTextField c=new JTextField();JLabel result=new JLabel("Enter Celsius temperature");JButton convert=new JButton("Convert to Fahrenheit");f.setLayout(new GridLayout(3,2,8,8));f.add(new JLabel("Celsius:"));f.add(c);f.add(convert);f.add(result);convert.addActionListener(e->{try{double value=Double.parseDouble(c.getText());result.setText(String.format("%.2f °F",value*9/5+32));}catch(NumberFormatException ex){result.setText("Enter a valid number");}});f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setSize(380,150);f.setLocationRelativeTo(null);f.setVisible(true);});}
}
