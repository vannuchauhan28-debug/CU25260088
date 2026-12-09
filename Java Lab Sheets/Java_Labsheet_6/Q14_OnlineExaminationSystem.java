class InvalidMarksException extends Exception {
  InvalidMarksException(String message) { super(message); }
}
public class Q14_OnlineExaminationSystem {
  static void validateMarks(int marks) throws InvalidMarksException { if (marks < 0 || marks > 100) throw new InvalidMarksException("Marks must be between 0 and 100"); }
  public static void main(String[] args) {
    try { validateMarks(105); } catch (InvalidMarksException e) { System.out.println(e.getMessage()); }
  }
}
