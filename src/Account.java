import java.util.ArrayList;
import java.util.List;

public class Account {
    private double balance;
    private String accountHolder;
    private List<Double> transactionHistory;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        addToHistory(amount);
        System.out.println("Successfully deposited: $" + amount);
    }

    public void processTransaction(double amount) throws InSufficientFundsException {

        if (amount < 0) {
            throw new IllegalArgumentException("Transaction amount cannot be negative.");
        }

        if (amount > balance) {
            throw new InSufficientFundsException("Overdraft Error: Insufficient funds for this transaction.");
        }

        balance -= amount;
        addToHistory(-amount);
        System.out.println("Processing successful: $" + amount + " withdrawn.");
    }

    private void addToHistory(double amount) {
        transactionHistory.add(amount);

        if (transactionHistory.size() > 5) {
            transactionHistory.remove(0);
        }
    }

    public void printMiniStatement() {
        System.out.println("\n--- FinSafe Mini Statement ---");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("Recent Transactions:");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (int i = 0; i < transactionHistory.size(); i++) {
                double txn = transactionHistory.get(i);
                String type = (txn > 0) ? "Deposit " : "Withdraw";
                System.out.println((i + 1) + ". " + type + ": $" + String.format("%.2f", Math.abs(txn)));
            }
        }
        System.out.println("------------------------------\n");
    }
}
