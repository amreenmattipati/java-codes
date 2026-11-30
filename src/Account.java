public class Account {
    String accountNumber;
    String accountHolderName;
    double balance;

    // Default constructor
    public Account() {
        this.accountNumber = "00000000";
        this.accountHolderName = "Unknown";
        this.balance = 0.0;
    }

    // Parameterized constructor
    public Account(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: $" + balance);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        // Initialize using default constructor
        Account acc1 = new Account();
        acc1.displayDetails();

        // Initialize using parameterized constructor
        Account acc2 = new Account("AC102938", "Amreen Mattipati", 15000.50);
        acc2.displayDetails();
    }
}
