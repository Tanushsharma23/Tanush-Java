class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Successfully withdrew: " + amount + " | Remaining balance: " + balance);
    }
}

public class BankAccountWithdrawal {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC1001", 5000.0);

        double[] testWithdrawals = {1500.0, 6000.0, -200.0};

        for (double amt : testWithdrawals) {
            System.out.println("\nAttempting to withdraw: " + amt);
            try {
                account.withdraw(amt);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction attempt completed.");
            }
        }
    }
}