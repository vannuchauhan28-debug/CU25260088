class Pair<A,B> { A first; B second; Pair(A first,B second){this.first=first;this.second=second;} }
public class Q04_GenericPair { public static void main(String[] args){Pair<String,Integer> p=new Pair<>("Marks",95);System.out.println(p.first+": "+p.second);} }
