public class Q09_ExceptionPropagation {
  static void levelTwo() { int result = 10 / 0; }
  static void levelOne() { levelTwo(); }
  public static void main(String[] args) {
    try { levelOne(); } catch (ArithmeticException e) { System.out.println("Exception propagated to main: " + e); }
  }
}
