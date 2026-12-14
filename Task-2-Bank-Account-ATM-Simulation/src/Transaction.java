
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String transactionType;
    private double amount;
    private double balanceAfterTransaction;
    private LocalDateTime timestamp;

    public Transaction(String transactionType, double amount,
                       double balanceAfterTransaction) {

        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.timestamp = LocalDateTime.now();
    }

    public void displayTransaction() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("-----------------------------------");
        System.out.println("Transaction Type: " + transactionType);
        System.out.printf("Amount: ₹%.2f%n", amount);
        System.out.printf("Balance After Transaction: ₹%.2f%n",
                balanceAfterTransaction);
        System.out.println("Date & Time: " + timestamp.format(formatter));
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}

