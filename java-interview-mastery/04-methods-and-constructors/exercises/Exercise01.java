/**
 * Exercise 01: Method and Constructor Practice
 * 
 * TASK: Implement a BankAccount class with the following requirements.
 */
public class Exercise01 {
    
    public static void main(String[] args) {
        System.out.println("=== BankAccount Exercise ===\n");
        
        // TODO: Uncomment and test after implementing BankAccount
        // BankAccount acc1 = new BankAccount();
        // System.out.println(acc1);  // Should show default values
        
        // BankAccount acc2 = new BankAccount("John Doe");
        // System.out.println(acc2);  // Should show name and default balance
        
        // BankAccount acc3 = new BankAccount("Jane Doe", 1000.0);
        // System.out.println(acc3);  // Should show name and balance
        
        // Test deposit and withdraw
        // acc3.deposit(500);
        // System.out.println("After deposit: " + acc3.getBalance());
        
        // acc3.withdraw(200);
        // System.out.println("After withdraw: " + acc3.getBalance());
        
        // Test overloaded transfer methods
        // acc3.transfer(acc2, 100);  // Transfer to another account
        // System.out.println("After transfer to acc2:");
        // System.out.println("acc3 balance: " + acc3.getBalance());
        // System.out.println("acc2 balance: " + acc2.getBalance());
    }
}

/**
 * TODO: Implement BankAccount class with:
 * 
 * Fields:
 * - accountNumber (String) - auto-generated
 * - accountHolder (String)
 * - balance (double)
 * - static nextAccountNumber (int) - for generating unique account numbers
 * 
 * Constructors (use constructor chaining):
 * - BankAccount() - default holder "Unknown", balance 0
 * - BankAccount(String holder) - given holder, balance 0
 * - BankAccount(String holder, double initialBalance)
 * 
 * Methods:
 * - deposit(double amount) - add to balance
 * - withdraw(double amount) - subtract from balance (check for sufficient funds)
 * - getBalance() - return balance
 * - transfer(BankAccount target, double amount) - transfer to another account
 * - toString() - return string representation
 */
class BankAccount {
    // TODO: Implement the class
}
