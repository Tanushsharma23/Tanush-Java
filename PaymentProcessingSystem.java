interface Payment {
    void makePayment(double amount);
    void generateReceipt();
}

class CreditCardPayment implements Payment {
    private double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Paid $" + amount + " using Credit Card.");
    }

    @Override
    public void generateReceipt() {
        System.out.println("[Credit Card Receipt] Amount Charged: $" + lastAmount + " | Status: Approved");
    }
}

class UPIPayment implements Payment {
    private double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Paid $" + amount + " via UPI.");
    }

    @Override
    public void generateReceipt() {
        System.out.println("[UPI Receipt] Amount Transferred: $" + lastAmount + " | Status: Instant Settlement");
    }
}

class CashPayment implements Payment {
    private double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Received $" + amount + " in Cash.");
    }

    @Override
    public void generateReceipt() {
        System.out.println("[Cash Receipt] Cash Tendered: $" + lastAmount + " | Status: Paid in Full");
    }
}

public class PaymentProcessingSystem {
    public static void main(String[] args) {
        Payment payment;

        payment = new CreditCardPayment();
        payment.makePayment(250.00);
        payment.generateReceipt();

        System.out.println();

        payment = new UPIPayment();
        payment.makePayment(75.50);
        payment.generateReceipt();

        System.out.println();

        payment = new CashPayment();
        payment.makePayment(40.00);
        payment.generateReceipt();
    }
}
