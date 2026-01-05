public class Bank {

    // Array that stores references to all Account objects managed by the bank
    // The size of this array is fixed by the capacity passed to the constructor
    private Account[] accounts;

    // Tracks how many accounts are currently stored in the array
    // Also represents the next available index for insertion
    private int accountCount;

    // Constructor: initializes the bank with a maximum number of accounts
    public Bank(int capacity) {
        accounts = new Account[capacity]; // Create array to hold account references
        accountCount = 0;                 // No accounts stored initially
    }

    // Adds a new account to the bank
    // Returns true if successful, false if the bank is full
    public boolean addAccount(Account account) {

        // Check if the bank has reached maximum capacity
        if (accountCount >= accounts.length) {
            return false;
        }

        // Store the account at the next available position
        accounts[accountCount++] = account;

        return true;
    }

    // Retrieves an account by its unique account ID
    // Returns the matching Account object or null if not found
    public Account getAccount(int accountID) {

        // Iterate only over active accounts (0 to accountCount - 1)
        for (int i = 0; i < accountCount; i++) {

            // Compare stored account ID with the requested ID
            if (accounts[i].getAccountID() == accountID) {
                return accounts[i]; // Return reference to the matching account
            }
        }

        // No account with the given ID exists
        return null;
    }

    // Deletes an account by account ID
    // Returns true if deletion succeeds, false if the account is not found
    public boolean deleteAccount(int accountID) {

        // Search for the account to delete
        for (int i = 0; i < accountCount; i++) {

            if (accounts[i].getAccountID() == accountID) {

                // Replace the deleted account with the last account in the array
                // This avoids shifting elements and keeps deletion O(1)
                accounts[i] = accounts[accountCount - 1];

                // Remove reference to the old last element
                accounts[accountCount - 1] = null;

                // Decrease active account count
                accountCount--;

                return true;
            }
        }

        // Account ID not found
        return false;
    }
}
