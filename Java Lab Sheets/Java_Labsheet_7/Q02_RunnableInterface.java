public class Q02_RunnableInterface { public static void main(String[] a) { Runnable task=()->System.out.println("Runnable thread running"); new Thread(task).start(); } }
