public class Q03_NumberFormatException {
  public static void main(String[] args) {
    try { int age = Integer.parseInt("twenty"); }
    catch (NumberFormatException e) { System.out.println("The supplied value is not a valid integer."); }
  }
}
