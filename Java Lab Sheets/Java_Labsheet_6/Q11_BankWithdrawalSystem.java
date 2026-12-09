class InsufficientBalanceException extends Exception {
  InsufficientBalanceException(String message) { super(message); }
}
public class Q11_BankWithdrawalSystem {
  public static void main(String[] args) {
    double balance = 5000, withdrawal = 6000;
    try {
      if (withdrawal > balance) throw new InsufficientBalanceException("Insufficient balance");
      balance -= withdrawal;
    } catch (InsufficientBalanceException e) { System.out.println(e.getMessage()); }
  }
}
