import java.util.ArrayList;
class StudentRecord<T> { T name,roll; StudentRecord(T n,T r){name=n;roll=r;} }
public class Q15_MiniGenericStudentManagement { public static void main(String[] args){ArrayList<StudentRecord<String>> students=new ArrayList<>();students.add(new StudentRecord<>("Vanshika","CU25260088"));for(StudentRecord<String>s:students)System.out.println(s.name+" "+s.roll);} }
