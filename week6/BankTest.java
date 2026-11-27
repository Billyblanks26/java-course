/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Program: BankTest.java
 * Description: Tests BankAccount creation, deposits, withdrawals, negative
 *              amount rejection, and insufficient-funds protection.
 */
public class BankTest {

    public static void main(String[] args) {
        System.out.println("=== OPENING ACCOUNT ===");
        BankAccount myAccount = new BankAccount("ACC-001", "Alice Wanjiku", 5000.00);
        System.out.println("Account Holder: " + myAccount.getAccountHolderName());
        System.out.println("Initial Balance: KSh " + myAccount.getBalance());

        System.out.println("\n=== DEPOSITING ===");
        myAccount.deposit(2500.50);
        myAccount.deposit(-100); // Rejected: negative amount

        System.out.println("\n=== WITHDRAWING ===");
        myAccount.withdraw(2000);
        myAccount.withdraw(10000); // Rejected: insufficient funds
        myAccount.withdraw(-50);   // Rejected: negative amount

        System.out.println("\n=== FINAL STATE ===");
        System.out.println("Final Balance: KSh " + myAccount.getBalance());
    }
}
