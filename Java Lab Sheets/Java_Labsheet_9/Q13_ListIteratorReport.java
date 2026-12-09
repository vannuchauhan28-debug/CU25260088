import java.util.*;
public class Q13_ListIteratorReport { public static void main(String[] args){ArrayList<String> subjects=new ArrayList<>(Arrays.asList("Java","DBMS","OS"));ListIterator<String> it=subjects.listIterator();while(it.hasNext())System.out.println(it.next());} }
