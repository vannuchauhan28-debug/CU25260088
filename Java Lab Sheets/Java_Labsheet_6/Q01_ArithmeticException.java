public class Q01_ArithmeticException {
  public static void main(String[] args) {
    try { System.out.println(25 / 0); }
    catch (ArithmeticException e) { System.out.println("Cannot divide by zero."); }
  }
}
