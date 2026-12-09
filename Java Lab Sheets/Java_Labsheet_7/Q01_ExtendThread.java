class CounterThread extends Thread { public void run() { for(int i=1;i<=5;i++) System.out.println(getName()+": "+i); } }
public class Q01_ExtendThread { public static void main(String[] a) { new CounterThread().start(); } }
