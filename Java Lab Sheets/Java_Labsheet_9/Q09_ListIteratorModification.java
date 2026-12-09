import java.util.*;
public class Q09_ListIteratorModification { public static void main(String[] args){ArrayList<Integer> n=new ArrayList<>(Arrays.asList(1,2,3));ListIterator<Integer> it=n.listIterator();while(it.hasNext()){int v=it.next();if(v==2)it.set(20);}System.out.println(n);} }
