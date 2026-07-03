// Test runner that implements the mandatory try-catch handling for checked exceptions
public class MainExceptionTest {
    public static void main(String[] args) {
        PaymentSystem system = new PaymentSystem();

        System.out.println("Initial Balance: UGX " + system.getBalance());

        // Test Case 1: Successful withdrawal within limits
        try {
            System.out.println("\nAttempting to withdraw UGX 300000.00...");
            system.withdraw(300_000.00);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        // Test Case 2: Over-withdrawal expected to throw the exception
        try {
            System.out.println("\nAttempting to withdraw UGX 400000.00...");
            system.withdraw(400_000.00); // Exceeds remaining UGX 200000.00 balance
        } catch (InsufficientFundsException e) {
            // Handling the enforced checked exception
            System.out.println("[CRITICAL ERROR] " + e.getMessage());
            System.out.println("Insufficient Amount, Needed: UGX " + e.getShortfall());
        }
    }
}