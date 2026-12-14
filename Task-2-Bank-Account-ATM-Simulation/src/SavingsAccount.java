

public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String accountNumber, Customer customer,
                          double initialBalance, double interestRate) {

        super(accountNumber, customer, initialBalance);

        if (interestRate < 0) {
            throw new IllegalArgumentException(
                    "Interest rate cannot be negative.");
        }

        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds in savings account.");
        }

        balance -= amount;

        logTransaction("WITHDRAWAL", amount);

        System.out.println("Withdrawal successful!");
        System.out.printf("Remaining Balance: ₹%.2f%n", balance);
    }

    public void calculateInterest() {

        double interest = balance * interestRate / 100;

        balance += interest;

        logTransaction("INTEREST CREDITED", interest);

        System.out.println("\nInterest credited successfully!");
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
        System.out.printf("Interest Amount: ₹%.2f%n", interest);
        System.out.printf("Updated Balance: ₹%.2f%n", balance);
    }

    public double getInterestRate() {
        return interestRate;
    }
}
