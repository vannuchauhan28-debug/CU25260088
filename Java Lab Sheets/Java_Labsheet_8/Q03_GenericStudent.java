class Student<T> { T rollNumber; Student(T rollNumber){this.rollNumber=rollNumber;} }
public class Q03_GenericStudent { public static void main(String[] args){System.out.println(new Student<String>("CU25260088").rollNumber);} }
