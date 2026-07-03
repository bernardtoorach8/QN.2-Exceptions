// Class utilizing the custom exception for balance validation
public class PaymentSystem {
    private double balance = 500_000.00; 

    // Method declares the custom exception using the 'throws' keyword
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(
                "Transaction denied: Insufficient funds.", shortfall
            );
        }
        
        balance -= amount;
        System.out.println("Withdrawal successful! Remaining balance: UGX " + balance);
    }

    public double getBalance() {
        return balance;
    }
}