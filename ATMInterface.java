import java.util.Scanner;

/**
 * A simple ATM Interface simulation that allows users to:
 * - Check balance
 * - Withdraw money (with validation)
 * - Deposit money
 * - Exit the system
 */
public class ATMInterface {

    private static Scanner scanner = new Scanner(System.in);
    private static ATM atm;

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("          ATM INTERFACE           ");
        System.out.println("==================================");

        // Create a bank account with initial balance
        BankAccount userAccount = new BankAccount(1000.0); // Starting with $1000

        // Create ATM and connect it to the user's account
        atm = new ATM(userAccount, scanner);

        // Display welcome message
        System.out.println("Welcome to the ATM!");
        System.out.println("Your account has been initialized with $1000.00");
        System.out.println();

        boolean exit = false;

        while (!exit) {
            displayMenu();

            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    atm.withdraw();
                    break;
                case 3:
                    atm.deposit();
                    break;
                case 4:
                    exit = true;
                    System.out.println("\nThank you for using our ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }

            if (!exit) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine(); // Wait for user to press Enter
            }
        }

        scanner.close();
    }

    /**
     * Displays the ATM menu options
     */
    private static void displayMenu() {
        System.out.println("\n========== ATM MENU ==========");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");
        System.out.println("==============================");
        System.out.print("Please select an option (1-4): ");
    }

    /**
     * Gets user's menu choice with validation
     * @return user's choice as integer
     */
    private static int getUserChoice() {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= 4) {
                    return choice;
                } else {
                    System.out.print("Please enter a number between 1 and 4: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number (1-4): ");
            }
        }
    }
}

/**
 * Represents the ATM machine with methods for various transactions
 */
class ATM {
    private final Scanner scanner;
    private final BankAccount account;

    /**
     * Constructor that connects ATM to a bank account
     * @param account the user's bank account
     * @param scanner the one scanner that reads the keyboard
     */
    public ATM(BankAccount account, Scanner scanner) {
        this.account = account;
        this.scanner = scanner;
    }

    /**
     * Method to check the current balance
     */
    public void checkBalance() {
        double balance = account.getBalance();
        System.out.printf("\nYour current balance is: $%.2f\n", balance);
    }

    /**
     * Method to withdraw money from the account
     */
    public void withdraw() {
        System.out.print("\nEnter amount to withdraw: $");
        double amount = getValidAmount();

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (account.getBalance() < amount) {
            System.out.printf("Insufficient funds. Your current balance is: $%.2f\n", account.getBalance());
            return;
        }

        if (amount > 500) {
            System.out.println("Maximum withdrawal limit is $500 per transaction.");
            return;
        }

        account.withdraw(amount);
        System.out.printf("Successfully withdrew $%.2f\n", amount);
        System.out.printf("New balance: $%.2f\n", account.getBalance());
    }

    /**
     * Method to deposit money into the account
     */
    public void deposit() {
        System.out.print("\nEnter amount to deposit: $");
        double amount = getValidAmount();

        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        if (amount > 1000) {
            System.out.println("Maximum deposit limit is $1000 per transaction.");
            return;
        }

        account.deposit(amount);
        System.out.printf("Successfully deposited $%.2f\n", amount);
        System.out.printf("New balance: $%.2f\n", account.getBalance());
    }

    /**
     * Helper method to get a valid monetary amount from user
     * @return valid amount as double
     */
    private double getValidAmount() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                double amount = Double.parseDouble(input);

                if (!Double.isFinite(amount)) { // "NaN" and "Infinity" also parse as doubles
                    System.out.print("Invalid amount. Please enter a valid number: $");
                    continue;
                }

                if (amount < 0) {
                    System.out.print("Amount cannot be negative. Please enter a positive amount: $");
                    continue;
                }

                return amount;
            } catch (NumberFormatException e) {
                System.out.print("Invalid amount. Please enter a valid number: $");
            }
        }
    }
}

/**
 * Represents the user's bank account with balance management
 */
class BankAccount {
    private double balance;

    /**
     * Constructor to initialize account with starting balance
     * @param initialBalance starting balance
     */
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    /**
     * Gets the current account balance
     * @return current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Withdraws money from the account
     * @param amount amount to withdraw
     * @return true if withdrawal successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (balance >= amount && amount > 0) {
            balance -= amount;
            return true;
        }
        return false;
    }

    /**
     * Deposits money into the account
     * @param amount amount to deposit
     * @return true if deposit successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
}
