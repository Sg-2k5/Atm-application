public class Transactions {

    private String transactionType;
    private double amount;
    private String bankingMode;
    private double balanceAfterTransaction;

    public Transactions(String transactionType,
                        double amount,
                        String bankingMode,
                        double balanceAfterTransaction) {

        this.transactionType = transactionType;
        this.amount = amount;
        this.bankingMode=bankingMode;
        this.balanceAfterTransaction = balanceAfterTransaction;
    }

    public String getBankingMode() {
        return bankingMode;
    }

    public void displayTransaction() {

        System.out.println("Transaction Type: " + transactionType);
        System.out.println("Amount: " + amount);
        System.out.println("Banking Mode: " + bankingMode);
        System.out.println("Balance After Transaction: "
                           + balanceAfterTransaction);

        System.out.println("----------------------------");
    }
}