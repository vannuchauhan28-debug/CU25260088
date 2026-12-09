class Result<T> { T value; Result(T value){this.value=value;} }
public class Q02_GenericResult { public static void main(String[] args){System.out.println(new Result<Integer>(85).value);} }
