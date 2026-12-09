public class Q08_NestedTryCatch {
  public static void main(String[] args) {
    try {
      try { int[] values = null; System.out.println(values.length); }
      catch (NullPointerException e) { System.out.println("Inner catch: array is null"); }
    } catch (Exception e) { System.out.println("Outer catch: unexpected error"); }
  }
}
