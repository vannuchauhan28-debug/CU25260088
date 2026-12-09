class InvalidDosageException extends Exception {
  InvalidDosageException(String message) { super(message); }
}
public class Q13_PharmaceuticalDrugDosageValidation {
  static void validate(double dosage) throws InvalidDosageException { if (dosage <= 0) throw new InvalidDosageException("Dosage must be greater than zero"); }
  public static void main(String[] args) {
    try { validate(0); } catch (InvalidDosageException e) { System.out.println(e.getMessage()); }
  }
}
