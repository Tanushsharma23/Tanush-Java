import java.util.ArrayList;
import java.util.List;

abstract class Payment {
    protected String orderId;
    protected double amount;

    Payment(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    protected boolean isValidAmount() {
        if (amount <= 0) {
            System.out.println("[" + orderId + "] Failed: Invalid payment amount ($" + amount + ").");
            return false;
        }
        return true;
    }

    abstract void processPayment();

    
    void processPayment(String transactionRef) {
        System.out.println("[" + orderId + "] Ref: " + transactionRef);
        processPayment();
    }

    void printSummary(String method, String status) {
        System.out.println("Summary -> Order: " + orderId
                + " | Method: " + method
                + " | Amount: $" + amount
                + " | Status: " + status);
    }
}

class CreditCardPayment extends Payment {
    private String cardLast4;

    CreditCardPayment(String orderId, double amount, String cardLast4) {
        super(orderId, amount);
        this.cardLast4 = cardLast4;
    }

    @Override
    void processPayment() {
        if (!isValidAmount()) {
            printSummary("Credit Card (*" + cardLast4 + ")", "REJECTED");
            return;
        }
        System.out.println("Authorizing card ending in " + cardLast4 + " for $" + amount + "...");
        printSummary("Credit Card (*" + cardLast4 + ")", "SUCCESS");
    }
}

class UPIPayment extends Payment {
    private String upiId;

    UPIPayment(String orderId, double amount, String upiId) {
        super(orderId, amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        if (!isValidAmount()) {
            printSummary("UPI (" + upiId + ")", "REJECTED");
            return;
        }
        System.out.println("Sending UPI collect request to " + upiId + " for $" + amount + "...");
        printSummary("UPI (" + upiId + ")", "SUCCESS");
    }
}

class NetBankingPayment extends Payment {
    private String bankName;

    NetBankingPayment(String orderId, double amount, String bankName) {
        super(orderId, amount);
        this.bankName = bankName;
    }

    @Override
    void processPayment() {
        if (!isValidAmount()) {
            printSummary("NetBanking (" + bankName + ")", "REJECTED");
            return;
        }
        System.out.println("Redirecting to " + bankName + " portal for $" + amount + "...");
        printSummary("NetBanking (" + bankName + ")", "SUCCESS");
    }
}

public class PaymentSystemDemo {
    public static void main(String[] args) {
        List<Payment> orders = new ArrayList<>();
        orders.add(new CreditCardPayment("ORD-1001", 129.99, "4242"));
        orders.add(new UPIPayment("ORD-1002", 49.50, "user@okaxis"));
        orders.add(new NetBankingPayment("ORD-1003", -15.00, "HDFC Bank"));

        for (Payment p : orders) {
            p.processPayment();
            System.out.println();
        }

       
        Payment extra = new UPIPayment("ORD-1004", 75.00, "buyer@upi");
        extra.processPayment("TXN-998877");
    }
}