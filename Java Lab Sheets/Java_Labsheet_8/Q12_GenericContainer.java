class Container<T extends Number> { T number; Container(T number){this.number=number;} double doubleValue(){return number.doubleValue();} }
public class Q12_GenericContainer { public static void main(String[] args){System.out.println(new Container<Integer>(25).doubleValue());} }
