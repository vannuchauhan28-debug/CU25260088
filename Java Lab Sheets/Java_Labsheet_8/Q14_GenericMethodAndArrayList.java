import java.util.ArrayList;
class GenericFilter { static <T> ArrayList<T> copy(ArrayList<T> input){return new ArrayList<>(input);} }
public class Q14_GenericMethodAndArrayList { public static void main(String[] args){ArrayList<String> a=new ArrayList<>();a.add("Java");System.out.println(GenericFilter.copy(a));} }
