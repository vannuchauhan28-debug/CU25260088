import java.util.concurrent.ThreadLocalRandom;
public class Q05_RandomNamedThreads { public static void main(String[] a) { for(int i=1;i<=3;i++){ int n=ThreadLocalRandom.current().nextInt(1,100); new Thread(()->System.out.println("Random: "+n),"T"+i).start(); } } }
