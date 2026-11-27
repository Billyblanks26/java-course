/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Class: BankAccount.java
 * Description: Domain model representing a bank account with encapsulated
 *              balance protection (no setBalance() method; modifications occur
 *              only through validated deposit() and withdraw() methods).
 */
public class BankAccount {

    // Private fields
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor with initial balance validation
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;

        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Warning: Initial balance cannot be negative. Set to 0.");
        }
    }

    // Read-only getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Note: Intentionally NO setBalance() method; balance changes only via deposit() and withdraw().

    // Business logic: deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited: KSh %.2f. New Balance: KSh %.2f%n", amount, balance);
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }

    // Business logic: withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return;
        }

        if (amount > balance) {
            System.out.println("Error: Insufficient funds. Available balance: KSh " + balance);
            return;
        }

        balance -= amount;
        System.out.printf("Withdrew: KSh %.2f. New Balance: KSh %.2f%n", amount, balance);
    }
}
