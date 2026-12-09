import java.util.*;
public class Q15_MiniStudentCollectionManagement { public static void main(String[] args){Map<String,String> students=new LinkedHashMap<>();students.put("CU25260088","Vanshika");for(Map.Entry<String,String> s:students.entrySet())System.out.println(s.getKey()+" "+s.getValue());} }
