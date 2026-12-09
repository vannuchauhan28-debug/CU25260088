class InvalidStockException extends Exception {
  InvalidStockException(String message) { super(message); }
}
public class Q15_PharmacyInventorySystem {
  static void issueMedicine(int stock, int quantity) throws InvalidStockException { if (quantity > stock) throw new InvalidStockException("Requested quantity exceeds available stock"); }
  public static void main(String[] args) {
    try { issueMedicine(10, 15); } catch (InvalidStockException e) { System.out.println(e.getMessage()); }
  }
}
