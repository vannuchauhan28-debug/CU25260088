public class Q06_UsingThrow {
  static void validate(int score) { if (score < 0) throw new IllegalArgumentException("Score cannot be negative"); }
  public static void main(String[] args) {
    try { validate(-1); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
  }
}
