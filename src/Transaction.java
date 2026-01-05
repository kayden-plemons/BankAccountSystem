// Represents a single, immutable financial transaction (deposit or withdrawal)
// Once created, a Transaction object can never be modified
public final class Transaction {

    // Type of transaction (e.g., "DEPOSIT" or "WITHDRAW")
    // Marked final so it cannot be changed after construction
    private final String type;

    // Amount of money involved in the transaction
    // Marked final to enforce immutability
    private final int amount;

    // Constructor: initializes a transaction with a type and amount
    // This is the only time the fields are assigned
    public Transaction(String type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    // Returns the transaction type
    // No setter exists, so the value cannot be changed
    public String getType() {
        return type;
    }

    // Returns the transaction amount
    // Read-only access maintains immutability
    public int getAmount() {
        return amount;
    }

    // Returns a human-readable description of the transaction
    // Useful for printing account statements or logs
    @Override
    public String toString() {
        return type + ": $" + amount;
    }
}
