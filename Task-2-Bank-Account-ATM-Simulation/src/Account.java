

import java.util.Objects;

public abstract class Account {

    protected String accountNumber;
    protected Customer customer;
    protected double balance;
    protected TransactionLog transactionLog;

    public Account(String accountNumber, Customer customer, double initialBalance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = initialBalance;
        this.transactionLog = new TransactionLog();
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }

        balance += amount;

        logTransaction("DEPOSIT", amount);

        System.out.println("Deposit successful!");
        System.out.printf("Updated Balance: ₹%.2f%n", balance);
    }

    public abstract void withdraw(double amount)
            throws InsufficientFundsException;

    protected void logTransaction(String type, double amount) {

        Transaction transaction = new Transaction(type, amount, balance);

        transactionLog.addTransaction(transaction);
    }

    public void displayAccountDetails() {

        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customer.getName());
        System.out.printf("Current Balance: ₹%.2f%n", balance);
        System.out.println("=====================================");
    }

    public void displayTransactionHistory() {
        transactionLog.displayTransactions();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public TransactionLog getTransactionLog() {
        return transactionLog;
    }
}
