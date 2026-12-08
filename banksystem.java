class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    public BankAccount(int accountNumber, String accountHolderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = Math.max(0.0, openingBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance for withdrawal.");
        } else {
            balance -= amount;
        }
    }

    public void displayBalance() {
        System.out.printf("Account %d (%s) Balance: %.2f%n", accountNumber, accountHolderName, balance);
    }
}

public class banksystem {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(2523, "Tanush");
        BankAccount a2 = new BankAccount(4532, "Ankit", 5000);

        a1.deposit(2000);
        a2.withdraw(1500);

        a1.displayBalance();
        a2.displayBalance();
    }
}
