class Box<T> { private T value; Box(T value){this.value=value;} T get(){return value;} }
public class Q01_GenericBox { public static void main(String[] args){ System.out.println(new Box<String>("Hello").get()); } }
