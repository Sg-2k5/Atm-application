import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class User extends Account {

    private BigInteger accountNumber;
    private double balance;
    private String cardNumber;
    private String pin;

    private List<Transactions> transactionHistory;

    public User(String name, String username, String password,
                BigInteger accountNumber, double balance,
                String cardNumber, String pin) {

        super(name, username, password);

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.cardNumber = cardNumber;
        this.pin = pin;

        this.transactionHistory = new ArrayList<>();
    }

    public BigInteger getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getPin() {
        return pin;
    }

    public List<Transactions> getTransactionHistory() {
        return transactionHistory;
    }

    public boolean deposit(double amount, String bankingMode) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return false;
        }

        balance += amount;

        transactionHistory.add(
            new Transactions("Deposit", amount, bankingMode, balance)
        );

        System.out.println("Deposit successful!");
        System.out.println("Available balance: " + balance);

        return true;
    }

    public boolean withdraw(double amount, String bankingMode) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient account balance.");
            return false;
        }

        balance -= amount;

        transactionHistory.add(
            new Transactions("Withdrawal", amount, bankingMode, balance)
        );

        System.out.println("Withdrawal successful!");
        System.out.println("Available balance: " + balance);

        return true;
    }

    public void checkBalance() {
        System.out.println("Account Balance: " + balance);
    }

    @Override
    public void displayDashboard() {

        System.out.println("\n===== USER DASHBOARD =====");
        System.out.println("1. ATM Banking");
        System.out.println("2. Internet Banking");
        System.out.println("3. Logout");
    }
}