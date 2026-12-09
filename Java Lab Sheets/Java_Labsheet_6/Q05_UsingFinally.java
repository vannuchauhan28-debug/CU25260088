public class Q05_UsingFinally {
  public static void main(String[] args) {
    try { System.out.println("Opening resource"); }
    finally { System.out.println("Closing resource"); }
  }
}
