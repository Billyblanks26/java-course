/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 8)
 * Date: November 26, 2026
 *
 * Program: AbstractVsInterface.java
 * Description: Side-by-side comparison of abstract classes vs. interfaces
 *              using a payment processing domain. Demonstrates:
 *   - Abstract class: shared state + partial implementation (PaymentProcessor)
 *   - Interface: pure contract with no state (Refundable, Loggable)
 *   - A class can extend ONE abstract class but implement MANY interfaces
 */

// ============================================================
// ABSTRACT CLASS — shared state + partial implementation
// ============================================================
abstract class PaymentProcessor {

    protected String processorName;
    protected double transactionFee; // percentage (e.g. 2.5 means 2.5%)

    public PaymentProcessor(String processorName, double transactionFee) {
        this.processorName = processorName;
        this.transactionFee = transactionFee;
    }

    // Abstract — each payment type processes differently
    public abstract boolean processPayment(double amount);

    // Concrete shared method
    public double calculateFee(double amount) {
        return amount * (transactionFee / 100.0);
    }

    public void printReceipt(double amount) {
        System.out.printf("=== %s Receipt ===%n", processorName);
        System.out.printf("Amount     : KSh %.2f%n", amount);
        System.out.printf("Fee (%.1f%%): KSh %.2f%n", transactionFee, calculateFee(amount));
        System.out.printf("Total      : KSh %.2f%n", amount + calculateFee(amount));
    }
}

// ============================================================
// INTERFACES — pure contracts
// ============================================================
interface Refundable {
    boolean refund(double amount, String reason);
    String getRefundPolicy();
}

interface Loggable {
    void logTransaction(String transactionId, double amount, boolean success);
    String getLastLog();
}

// ============================================================
// CONCRETE CLASS — extends abstract + implements two interfaces
// ============================================================
class MpesaPayment extends PaymentProcessor implements Refundable, Loggable {

    private String lastLog = "";

    public MpesaPayment() {
        super("M-Pesa", 1.5);
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0 || amount > 150000) {
            System.out.println("M-Pesa: Invalid amount (must be 1 - 150,000 KSh).");
            logTransaction("TXN-" + System.currentTimeMillis(), amount, false);
            return false;
        }
        System.out.printf("M-Pesa: Processing KSh %.2f...%n", amount);
        printReceipt(amount);
        logTransaction("TXN-" + System.currentTimeMillis(), amount, true);
        return true;
    }

    @Override
    public boolean refund(double amount, String reason) {
        System.out.printf("M-Pesa Refund: KSh %.2f | Reason: %s%n", amount, reason);
        return true;
    }

    @Override
    public String getRefundPolicy() {
        return "M-Pesa refunds processed within 5 business days.";
    }

    @Override
    public void logTransaction(String transactionId, double amount, boolean success) {
        lastLog = "[" + transactionId + "] Amount: KSh " + amount + " | Status: " + (success ? "SUCCESS" : "FAILED");
        System.out.println("LOG: " + lastLog);
    }

    @Override
    public String getLastLog() { return lastLog; }
}

class CardPayment extends PaymentProcessor implements Refundable, Loggable {

    private String lastLog = "";

    public CardPayment() {
        super("Visa Card", 2.5);
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Card: Amount must be positive.");
            logTransaction("CARD-" + System.currentTimeMillis(), amount, false);
            return false;
        }
        System.out.printf("Visa Card: Authorising KSh %.2f...%n", amount);
        printReceipt(amount);
        logTransaction("CARD-" + System.currentTimeMillis(), amount, true);
        return true;
    }

    @Override
    public boolean refund(double amount, String reason) {
        System.out.printf("Visa Refund: KSh %.2f | Reason: %s%n", amount, reason);
        return true;
    }

    @Override
    public String getRefundPolicy() {
        return "Visa card refunds processed within 3-7 business days.";
    }

    @Override
    public void logTransaction(String transactionId, double amount, boolean success) {
        lastLog = "[" + transactionId + "] Amount: KSh " + amount + " | Status: " + (success ? "SUCCESS" : "FAILED");
        System.out.println("LOG: " + lastLog);
    }

    @Override
    public String getLastLog() { return lastLog; }
}

// ============================================================
// MAIN CLASS
// ============================================================
public class AbstractVsInterface {

    public static void main(String[] args) {
        System.out.println("=== ABSTRACT CLASS vs INTERFACE: PAYMENT SYSTEM ===\n");

        PaymentProcessor[] processors = { new MpesaPayment(), new CardPayment() };

        for (PaymentProcessor p : processors) {
            System.out.println("--- Testing: " + p.processorName + " ---");
            p.processPayment(5000.0);
            System.out.println();
            p.processPayment(-100.0); // Invalid
            System.out.println();

            // Downcast to interface reference for interface-specific methods
            if (p instanceof Refundable) {
                Refundable r = (Refundable) p;
                r.refund(500.0, "Item not received");
                System.out.println("Refund Policy: " + r.getRefundPolicy());
            }

            if (p instanceof Loggable) {
                System.out.println("Last log: " + ((Loggable) p).getLastLog());
            }
            System.out.println();
        }
    }
}
