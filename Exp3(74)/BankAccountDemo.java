package JAVA_PROGRAMS;

class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(int number, String name, double amount) {
        accountNumber = number;
        accountHolder = name;

        if (amount >= 0) {
            balance = amount;
        } else {
            balance = 0;
        }
    }
    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public double getBalance() {
        return balance;
    }
    // Setter method
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Invalid balance! Cannot be negative.");
        }
    }

    // Display method
    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println("--------------------");
    }
}
// Driver class
public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(101, "Gouse", 5000);

        // Display account details
        b1.display();

        // Set valid balance
        System.out.println("Setting balance to 8000");
        b1.setBalance(8000);
        System.out.println("Balance: " + b1.getBalance());

        // Try setting negative balance
        System.out.println("\nTrying negative balance");
        b1.setBalance(-2000);

        // Check balance again
        System.out.println("Balance: " + b1.getBalance());

        // Try creating account with negative balance
        System.out.println("\nCreating another account");
        BankAccount b2 = new BankAccount(102, "Rahul", -500);
        b2.display();
    }
}
