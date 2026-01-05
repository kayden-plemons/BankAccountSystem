// Represents a single bank account owned by one customer
// Stores account information, balance, and transaction history
public class Account {

    // Static field used to generate unique account IDs
    // Shared across all Account objects
    private static int nextID = 1000;

    // Unique identifier for this account
    private int accountID;

    // Account holder's first and last name
    private String fName;
    private String lName;

    // Current account balance
    private int balance;

    // Array storing the transaction history for this account
    // Each element references an immutable Transaction object
    private Transaction[] transactions;

    // Tracks how many transactions have been recorded so far
    private int transactionCount;

    // Constructor: creates a new account with initial information and balance
    public Account(String fName, String lName, int initialBalance) {

        // Assign a unique account ID and increment for the next account
        this.accountID = nextID++;

        // Store account holder information
        this.fName = fName;
        this.lName = lName;

        // Initialize account balance
        this.balance = initialBalance;

        // Create an array capable of storing up to 50 transactions
        this.transactions = new Transaction[50];

        // No transactions have occurred yet
        this.transactionCount = 0;
    }

    // Returns the unique account ID
    public int getAccountID() {
        return accountID;
    }

    // Returns the current account balance
    public int getBalance() {
        return balance;
    }

    // Deposits money into the account
    // Records the deposit as a new immutable Transaction
    public void deposit(int amount) {

        // Reject invalid deposit amounts
        if (amount <= 0) return;

        // Increase account balance
        balance += amount;

        // Record the transaction in the history
        transactions[transactionCount++] =
                new Transaction("DEPOSIT", amount);
    }

    // Withdraws money from the account
    // Returns true if successful, false if invalid or insufficient funds
    public boolean withdraw(int amount) {

        // Validate withdrawal amount and available balance
        if (amount <= 0 || amount > balance) return false;

        // Decrease account balance
        balance -= amount;

        // Record the withdrawal as a transaction
        transactions[transactionCount++] =
                new Transaction("WITHDRAW", amount);

        return true; // <-- see note below
    }
}
