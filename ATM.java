public class ATM {

    private double atmBalance;

    public ATM(double atmBalance) {
        this.atmBalance = atmBalance;
    }

    public double getAtmBalance() {
        return atmBalance;
    }

    public void loadCash(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        atmBalance += amount;

        System.out.println("ATM cash loaded successfully.");
    }

    public boolean dispenseCash(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (amount > atmBalance) {
            System.out.println("ATM has insufficient cash.");
            return false;
        }

        atmBalance -= amount;

        return true;
    }
}