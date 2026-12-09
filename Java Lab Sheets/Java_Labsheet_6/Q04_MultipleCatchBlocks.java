public class Q04_MultipleCatchBlocks {
  public static void main(String[] args) {
    try {
      int[] data = {1};
      System.out.println(data[2] / 0);
    } catch (ArithmeticException e) { System.out.println("Arithmetic exception caught."); }
      catch (ArrayIndexOutOfBoundsException e) { System.out.println("Array index exception caught."); }
  }
}
