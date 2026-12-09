class InvalidAgeException extends Exception {
  InvalidAgeException(String message) { super(message); }
}
public class Q12_HospitalPatientAgeValidation {
  static void validateAge(int age) throws InvalidAgeException { if (age < 0 || age > 120) throw new InvalidAgeException("Invalid patient age"); }
  public static void main(String[] args) {
    try { validateAge(150); } catch (InvalidAgeException e) { System.out.println(e.getMessage()); }
  }
}
