class Employee<T> { T id; Employee(T id){this.id=id;} }
public class Q06_GenericEmployee { public static void main(String[] args){System.out.println(new Employee<Integer>(101).id);} }
