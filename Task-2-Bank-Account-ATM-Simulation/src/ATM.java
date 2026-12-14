
import java.util.Scanner;

public class ATM {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Customer customer = new Customer("C001", "Siddhi", "1234");

        SavingsAccount savingsAccount =
                new SavingsAccount("SA1001", customer, 10000, 4.0);

        CheckingAccount checkingAccount =
                new CheckingAccount("CA1001", customer, 5000, 5000);

        Account[] accounts = {savingsAccount, checkingAccount};

        System.out.println("======================================");
        System.out.println("       BANK ACCOUNT & ATM SYSTEM      ");
        System.out.println("======================================");

        System.out.println("Welcome, " + customer.getName());

        try {

            System.out.print("Enter your 4-digit ATM PIN: ");
            String enteredPIN = scanner.nextLine();

            customer.verifyPIN(enteredPIN);

            boolean running = true;

            while (running) {

                System.out.println("\n========== ATM MAIN MENU ==========");
                System.out.println("1. Select Savings Account");
                System.out.println("2. Select Checking Account");
                System.out.println("3. Display Customer Details");
                System.out.println("4. Exit");
                System.out.println("===================================");

                int choice = readInt("Enter your choice: ");

                switch (choice) {

                    case 1:
                        accountMenu(savingsAccount, true);
                        break;

                    case 2:
                        accountMenu(checkingAccount, false);
                        break;

                    case 3:
                        System.out.println("\nCustomer ID: "
                                + customer.getCustomerId());
                        System.out.println("Customer Name: "
                                + customer.getName());
                        break;

                    case 4:
                        running = false;
                        System.out.println(
                                "Thank you for using our ATM. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (InvalidPINException e) {

            System.out.println("Access denied: " + e.getMessage());

        } finally {

            System.out.println("\nATM session ended.");
        }

        scanner.close();
    }

    private static void accountMenu(Account account,
                                    boolean isSavings) {

        boolean active = true;

        while (active) {

            System.out.println("\n========== ACCOUNT MENU ==========");
            System.out.println("Account Number: "
                    + account.getAccountNumber());
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");

            if (isSavings) {
                System.out.println("4. Calculate Interest");
                System.out.println("5. View Transaction History");
                System.out.println("6. Back to Main Menu");
            } else {
                System.out.println("4. View Transaction History");
                System.out.println("5. Back to Main Menu");
            }

            System.out.println("==================================");

            int choice = readInt("Enter your choice: ");

            try {

                if (isSavings) {

                    switch (choice) {

                        case 1:
                            account.displayAccountDetails();
                            break;

                        case 2:
                            account.deposit(readAmount("Enter deposit amount: ₹"));
                            break;

                        case 3:
                            account.withdraw(readAmount("Enter withdrawal amount: ₹"));
                            break;

                        case 4:
                            ((SavingsAccount) account).calculateInterest();
                            break;

                        case 5:
                            account.displayTransactionHistory();
                            break;

                        case 6:
                            active = false;
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } else {

                    switch (choice) {

                        case 1:
                            account.displayAccountDetails();
                            break;

                        case 2:
                            account.deposit(readAmount("Enter deposit amount: ₹"));
                            break;

                        case 3:
                            account.withdraw(readAmount("Enter withdrawal amount: ₹"));
                            break;

                        case 4:
                            account.displayTransactionHistory();
                            break;

                        case 5:
                            active = false;
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }
                }

            } catch (InsufficientFundsException e) {

                System.out.println("Transaction failed: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Invalid amount: " + e.getMessage());
            }
        }
    }

    private static int readInt(String message) {

        while (true) {

            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readAmount(String message) {

        while (true) {

            try {
                System.out.print(message);

                double amount = Double.parseDouble(
                        scanner.nextLine().trim());

                if (!Double.isFinite(amount) || amount <= 0) {
                    System.out.println(
                            "Please enter a positive valid amount.");
                    continue;
                }

                return amount;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
