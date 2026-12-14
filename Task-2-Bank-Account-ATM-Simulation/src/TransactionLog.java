

import java.util.ArrayList;
import java.util.List;

public class TransactionLog {

    private List<Transaction> transactions;

    public TransactionLog() {
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {

        if (transaction != null) {
            transactions.add(transaction);
        }
    }

    public void displayTransactions() {

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }

        System.out.println("=========================================");
        System.out.println("Total Transactions: " + transactions.size());
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }
}
