class Account {
    protected String accountNumber;
    protected double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("[" + accountNumber + "] Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("[" + accountNumber + "] Deposited $" + amount + " | Balance: $" + balance);
    }

    void deposit(double amount, String description) {
        if (amount <= 0) {
            System.out.println("[" + accountNumber + "] Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("[" + accountNumber + "] Deposited $" + amount
                + " (" + description + ") | Balance: $" + balance);
    }

    void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("[" + accountNumber + "] Withdrawal of $" + amount + " rejected.");
            return;
        }
        balance -= amount;
        System.out.println("[" + accountNumber + "] Withdrew $" + amount + " | Balance: $" + balance);
    }

    double calculateInterest() {
        return 0.0;
    }
}

class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 500.0;
    private static final double INTEREST_RATE = 0.04;

    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[" + accountNumber + "] Invalid withdrawal amount.");
            return;
        }
        if (balance - amount < MIN_BALANCE) {
            System.out.println("[" + accountNumber + "] Rejected: must keep minimum balance of $" + MIN_BALANCE);
            return;
        }
        balance -= amount;
        System.out.println("[" + accountNumber + "] Savings withdrew $" + amount + " | Balance: $" + balance);
    }

    @Override
    double calculateInterest() {
        return balance * INTEREST_RATE;
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[" + accountNumber + "] Invalid withdrawal amount.");
            return;
        }
        if (amount > balance + overdraftLimit) {
            System.out.println("[" + accountNumber + "] Rejected: exceeds overdraft limit of $" + overdraftLimit);
            return;
        }
        balance -= amount;
        System.out.println("[" + accountNumber + "] Current withdrew $" + amount + " | Balance: $" + balance);
    }
}

public class BankingSystemDemo {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SAV-101", 1200.0),
            new CurrentAccount("CUR-201", 300.0, 500.0)
        };

        for (Account acc : accounts) {
            acc.deposit(200.0, "Monthly transfer");
            acc.withdraw(900.0); 
            System.out.println("[" + acc.accountNumber + "] Interest: $" + acc.calculateInterest());
            System.out.println();
        }
    }
}