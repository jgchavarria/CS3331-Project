// Define the interface
interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
}
 
// Implement the interface in a SavingsAccount class
class SavingsAccount implements BankAccount {
    private double balance;
 
    public SavingsAccount(double initialBalance) {
        this.balance = initialBalance;
    }
 
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " into Savings. New balance: $" + balance);
    }
 
    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from Savings. New balance: $" + balance);
        } else {
            System.out.println("Insufficient funds in Savings.");
        }
    }
 
    @Override
    public double getBalance() {
        return balance;
    }
}
 
// Implement the interface in a CheckingAccount class
class CheckingAccount implements BankAccount {
    private double balance;
 
    public CheckingAccount(double initialBalance) {
        this.balance = initialBalance;
    }
 
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " into Checking. New balance: $" + balance);
    }
 
    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from Checking. New balance: $" + balance);
        } else {
            System.out.println("Insufficient funds in Checking.");
        }
    }
 
    @Override
    public double getBalance() {
        return balance;
    }
}
 
// Main class to test the program
public class BankSystem {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(500);
        BankAccount checking = new CheckingAccount(1000);
 
        savings.deposit(200);
        savings.withdraw(100);
        checking.deposit(500);
        checking.withdraw(1200);
        System.out.println("Final Savings Balance: $" + savings.getBalance());
        System.out.println("Final Checking Balance: $" + checking.getBalance());
    }
}