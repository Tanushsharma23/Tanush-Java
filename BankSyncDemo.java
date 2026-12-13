class BankAccount {
    private int balance = 10000;

    public synchronized void withdraw(String threadName, int amount) {
        System.out.println(threadName + " is attempting to withdraw ₹" + amount);
        if (balance >= amount) {
            try {
                Thread.sleep(200); // Simulates processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance -= amount;
            System.out.println(threadName + " successfully withdrew ₹" + amount);
        } else {
            System.out.println(threadName + " failed: Insufficient balance (Current: ₹" + balance + ")");
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class BankSyncDemo {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw("User-1", 7000));
        Thread t2 = new Thread(() -> account.withdraw("User-2", 7000));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Remaining Balance: ₹" + account.getBalance());
    }
}
