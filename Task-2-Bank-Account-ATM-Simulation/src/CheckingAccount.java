
public class CheckingAccount extends Account {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, Customer customer,
                           double initialBalance, double overdraftLimit) {

        super(accountNumber, customer, initialBalance);

        if (overdraftLimit < 0) {
            throw new IllegalArgumentException(
                    "Overdraft limit cannot be negative.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException(
                    "Withdrawal exceeds available balance and overdraft limit.");
        }

        balance -= amount;

        logTransaction("WITHDRAWAL", amount);

        System.out.println("Withdrawal successful!");
        System.out.printf("Remaining Balance: ₹%.2f%n", balance);

        if (balance < 0) {
            System.out.println("Warning: You are using your overdraft facility.");
        }
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}

