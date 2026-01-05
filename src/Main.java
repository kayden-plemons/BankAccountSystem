import java.util.Scanner; // Used to read user input from the console

public class Main {

    // Entry point of the program
    public static void main(String[] args) {

        // Scanner object for reading all user input
        Scanner in = new Scanner(System.in);

        // Bank object that manages all accounts
        // Capacity of 100 means the bank can hold up to 100 accounts
        Bank bank = new Bank(100);

        System.out.println("--- Welcome to Plemons Bank! ---\n");

        int choice; // Stores the user’s menu selection

        // Main menu loop continues until user chooses option 6 (Exit)
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1) Create Account");
            System.out.println("2) Display Account");
            System.out.println("3) Deposit");
            System.out.println("4) Withdraw");
            System.out.println("5) Delete Account");
            System.out.println("6) Exit");
            System.out.print("Choose (1-6): ");

            // Read menu choice
            choice = in.nextInt();
            in.nextLine(); // Consume leftover newline to prevent input issues

            // Handle user choice
            switch (choice) {

                // ---------------- CREATE ACCOUNT ----------------
                case 1: {
                    System.out.print("First name: ");
                    String fName = in.nextLine();

                    System.out.print("Last name: ");
                    String lName = in.nextLine();

                    System.out.print("Initial balance: ");
                    int initial = in.nextInt();
                    in.nextLine(); // Consume newline

                    // Create a new Account object
                    Account a = new Account(fName, lName, initial);

                    // Ask the bank to store the account
                    boolean ok = bank.addAccount(a);

                    if (ok) {
                        // Account ID uniquely identifies this account
                        System.out.println("Account created! ID: " + a.getAccountID());
                    } else {
                        System.out.println("Bank is full. Could not create account.");
                    }
                    break;
                }

                // ---------------- DISPLAY ACCOUNT ----------------
                case 2: {
                    System.out.print("Enter account ID: ");
                    int id = in.nextInt();
                    in.nextLine();

                    // Retrieve account by ID
                    Account a = bank.getAccount(id);

                    if (a == null) {
                        System.out.println("Account not found.");
                    } else {
                        // Only displays balance for now
                        System.out.println("Balance: $" + a.getBalance());
                        // Future enhancement: print transaction history
                    }
                    break;
                }

                // ---------------- DEPOSIT ----------------
                case 3: {
                    System.out.print("Enter account ID: ");
                    int id = in.nextInt();
                    in.nextLine();

                    Account a = bank.getAccount(id);
                    if (a == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.print("Deposit amount: ");
                    int amt = in.nextInt();
                    in.nextLine();

                    // Perform deposit on the account
                    a.deposit(amt);

                    System.out.println("Balance is now: " + a.getBalance());
                    break;
                }

                // ---------------- WITHDRAW ----------------
                case 4: {
                    System.out.print("Enter account ID: ");
                    int id = in.nextInt();
                    in.nextLine();

                    Account a = bank.getAccount(id);
                    if (a == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.print("Withdraw amount: ");
                    int amt = in.nextInt();
                    in.nextLine();

                    // Withdraw returns false if invalid or insufficient funds
                    boolean ok = a.withdraw(amt);

                    if (!ok) {
                        System.out.println("Withdrawal failed (invalid amount or insufficient funds).");
                    } else {
                        System.out.println("Balance is now: " + a.getBalance());
                    }
                    break;
                }

                // ---------------- DELETE ACCOUNT ----------------
                case 5: {
                    System.out.print("Enter account ID to delete: ");
                    int id = in.nextInt();
                    in.nextLine();

                    // Ask the bank to remove the account
                    boolean ok = bank.deleteAccount(id);

                    System.out.println(ok ? "Account deleted." : "Account not found.");
                    break;
                }

                // ---------------- EXIT ----------------
                case 6:
                    System.out.println("Thanks for choosing Plemons Bank.");
                    break;

                // ---------------- INVALID INPUT ----------------
                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 6); // Loop until Exit is selected

        // Close scanner resource
        in.close();
    }
}
