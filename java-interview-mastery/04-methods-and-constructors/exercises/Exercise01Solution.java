/**
 * Exercise 01 Solution: BankAccount Implementation
 */
public class Exercise01Solution {
    
    public static void main(String[] args) {
        System.out.println("=== BankAccount Exercise ===\n");
        
        BankAccountSolution acc1 = new BankAccountSolution();
        System.out.println(acc1);
        
        BankAccountSolution acc2 = new BankAccountSolution("John Doe");
        System.out.println(acc2);
        
        BankAccountSolution acc3 = new BankAccountSolution("Jane Doe", 1000.0);
        System.out.println(acc3);
        
        System.out.println("\n--- Transactions ---");
        acc3.deposit(500);
        System.out.println("After deposit of 500: $" + acc3.getBalance());
        
        acc3.withdraw(200);
        System.out.println("After withdraw of 200: $" + acc3.getBalance());
        
        System.out.println("\n--- Transfer ---");
        acc3.transfer(acc2, 300);
        System.out.println("After transfer of 300 from acc3 to acc2:");
        System.out.println("acc3 balance: $" + acc3.getBalance());
        System.out.println("acc2 balance: $" + acc2.getBalance());
        
        System.out.println("\n--- Invalid Operations ---");
        acc3.withdraw(99999);  // Insufficient funds
        acc3.deposit(-100);    // Negative amount
    }
}

class BankAccountSolution {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    private static int nextAccountNumber = 1001;
    
    public BankAccountSolution(String holder, double initialBalance) {
        this.accountNumber = "ACC" + nextAccountNumber++;
        this.accountHolder = holder;
        this.balance = initialBalance >= 0 ? initialBalance : 0;
    }
    
    public BankAccountSolution(String holder) {
        this(holder, 0.0);
    }
    
    public BankAccountSolution() {
        this("Unknown");
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to " + accountNumber);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from " + accountNumber);
            return true;
        } else if (amount > balance) {
            System.out.println("Insufficient funds in " + accountNumber);
            return false;
        } else {
            System.out.println("Invalid withdrawal amount");
            return false;
        }
    }
    
    public boolean transfer(BankAccountSolution target, double amount) {
        if (withdraw(amount)) {
            target.deposit(amount);
            System.out.println("Transferred $" + amount + " from " + 
                accountNumber + " to " + target.accountNumber);
            return true;
        }
        return false;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    @Override
    public String toString() {
        return "BankAccount{" +
            "accountNumber='" + accountNumber + '\'' +
            ", holder='" + accountHolder + '\'' +
            ", balance=$" + balance +
            '}';
    }
}
