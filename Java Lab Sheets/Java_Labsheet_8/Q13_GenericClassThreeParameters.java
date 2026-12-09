class ThreeParameter<A,B,C> { A first; B second; C third; ThreeParameter(A f,B s,C t){first=f;second=s;third=t;} }
public class Q13_GenericClassThreeParameters { public static void main(String[] args){ThreeParameter<String,Integer,Boolean> x=new ThreeParameter<>("BCA",3,true);System.out.println(x.first+" "+x.second+" "+x.third);} }
