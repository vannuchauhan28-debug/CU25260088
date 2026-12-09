class InvalidRollException extends Exception {
  InvalidRollException(String message) { super(message); }
}
public class Q10_UserDefinedException {
  static void checkRoll(int roll) throws InvalidRollException { if (roll <= 0) throw new InvalidRollException("Roll number must be positive"); }
  public static void main(String[] args) {
    try { checkRoll(-5); } catch (InvalidRollException e) { System.out.println(e.getMessage()); }
  }
}
