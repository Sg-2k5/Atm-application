
import java.math.BigInteger;
import java.lang.NumberFormatException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Main {
    public static int getNum(Scanner sc) {
    try {
        return Integer.parseInt(sc.nextLine().trim());
    } catch ( NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
        return -1;
    }
}

   public static double getDouble(Scanner sc) {
    try {
        return Double.parseDouble(sc.nextLine().trim());
    } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
        return -1;
    }
}


public static BigInteger getBigInteger(Scanner sc) {
    try {
        String input = sc.nextLine().trim();
        return new BigInteger(input);
    } catch (NumberFormatException | NullPointerException e) {
        System.out.println("Invalid input. Please enter a valid large number.");
        return null; 
    }
}




	public static void createAdmin(Scanner sc, Bank bank) {

    System.out.println("\n===== CREATE ADMIN =====");

    System.out.print("Enter name: ");
    String name = sc.nextLine().trim();

    if (name.isEmpty()) {
        System.out.println("Name cannot be empty.");
        return;
    }

    System.out.print("Enter username: ");
    String newUsername = sc.nextLine().trim();

    if (newUsername.isEmpty()) {
        System.out.println("Username cannot be empty.");
        return;
    }

    if (bank.findAccount(newUsername) != null) {
        System.out.println("Username already exists.");
        return;
    }

    System.out.print("Enter password: ");
    String newPassword = sc.nextLine();

    if (newPassword.trim().isEmpty()) {
        System.out.println("Password cannot be empty.");
        return;
    }
    if (!newPassword.matches("^[A-Z](?=.*[^A-Za-z0-9\\s]).{7,}$")) {
        System.out.println("Invalid password! Must start with a capital letter, be 8 characters long, and include at least one special character.");
        return;
    }

    bank.addAccount(
        new Admin(name, newUsername, newPassword, false)
    );

    System.out.println("Admin created successfully.");
}





public static void createUser(Scanner sc, Bank bank) {

    System.out.println("\n===== CREATE USER =====");

    System.out.print("Enter name: ");
    String name = sc.nextLine().trim();

    if (name.isEmpty()) {
        System.out.println("Name cannot be empty.");
        return;
    }

    System.out.print("Enter username: ");
    String newUsername = sc.nextLine().trim();

    if (newUsername.isEmpty()) {
        System.out.println("Username cannot be empty.");
        return;
    }

    if (bank.findAccount(newUsername) != null) {
        System.out.println("Username already exists.");
        return;
    }

    System.out.print("Enter password: ");
    String newPassword = sc.nextLine();

    if (newPassword.trim().isEmpty()) {
        System.out.println("Password cannot be empty.");
        return;
    }
    if (!newPassword.matches("^[A-Z](?=.*[^A-Za-z0-9\\s]).{7,}$")) {
        System.out.println("Invalid password! Must start with a capital letter, be 8 characters long, and include at least one special character.");
        return;
    }
    System.out.print("Account Number: ");
    BigInteger accountNumber = getBigInteger(sc);
    if (accountNumber == null) {
        System.out.println("Account number must be a positive number.");
        return;
    }

    System.out.print("Enter initial balance: ");
    double balance = getDouble(sc);
    if ( balance < 0) {
        System.out.println("Initial balance must be a valid non-negative amount.");
        return;
    }

    System.out.print("Enter card number: ");
    String cardNumber = sc.nextLine().trim();

    if (cardNumber.isEmpty()) {

        System.out.println("Card number cannot be empty.");
        return;
    }

    if (!cardNumber.matches("\\d{5}")) {
        System.out.println("Card number must be exactly 5 digits.");
        return;
    }

    if (bank.findUserByCardNumber(cardNumber) != null) {
        System.out.println("Card number already exists.");
        return;
    }

    System.out.print("Enter PIN: ");
    String pin = sc.nextLine().trim();

    if (pin.isEmpty()) {
        System.out.println("PIN cannot be empty.");
        return;
    }
    if (!pin.matches("\\d{4}")) {
        System.out.println("PIN must be exactly 4 digits.");
        return;
    }

    bank.addAccount(
        new User(name, newUsername, newPassword,
                accountNumber, balance, cardNumber, pin));
    System.out.println("User created successfully.");

    
    }
   public static void depositAtmCash(Scanner sc,ATM atm) {
	   System.out.print("Enter amount to load into ATM: ");
       double amount = getDouble(sc);
       if(amount==-1){
        return;
       }
       
       atm.loadCash(amount);

	   
   }




    public static void adminLogin(Scanner sc, Bank bank, ATM atm) {
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Account account = bank.findAccount(username);

        if (!(account instanceof Admin) || !account.getPassword().equals(password)) {
            System.out.println("Invalid admin credentials.");
            return;
        }

        Admin admin = (Admin) account;
        System.out.println("\nWelcome, " + admin.getName());

        boolean loggedIn = true;
        while (loggedIn) {
            admin.displayDashboard();

            System.out.print("Enter your choice: ");
            int adminChoice = getNum(sc);

            switch (adminChoice) {
                case 1:
                    if (admin.isSuperAdmin()) {
                        createAdmin(sc, bank);
                    } else {
                        createUser(sc, bank);
                    }
                    break;
                case 2:
                    if (admin.isSuperAdmin()) {
                        createUser(sc, bank);
                    } else {
                        depositAtmCash(sc, atm);
                    }
                    break;
                case 3:
                    if (admin.isSuperAdmin()) {
                        depositAtmCash(sc, atm);
                    } else {
                        System.out.println("\nATM Cash Balance: " + atm.getAtmBalance());
                    }
                    break;
                case 4:
                    if (admin.isSuperAdmin()) {
                        System.out.println("\nATM Cash Balance: " + atm.getAtmBalance());
                    } else {
                        loggedIn = false;
                    }
                    break;
                case 5:
                    if (admin.isSuperAdmin()) {
                        loggedIn = false;
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }






    public static void userLogin(Scanner sc, Bank bank, ATM atm) {
        System.out.println("\n===== USER LOGIN =====");
        System.out.println("1. ATM Banking\n2. Internet Banking");

        System.out.print("Enter your choice: ");
        int loginChoice = getNum(sc);
        if (loginChoice == -1) {
            return;
        }

        switch (loginChoice) {
            case 1: {
                System.out.print("Enter card number: ");
                String cardNumber = sc.nextLine().trim();

                System.out.print("Enter PIN: ");
                String pin = sc.nextLine().trim();

                User user = bank.findUserByCardNumber(cardNumber);
                if (user == null || !user.getPin().equals(pin)) {
                    System.out.println("Invalid card or PIN.");
                    return;
                }

                System.out.println("\nWelcome, " + user.getName());
                boolean sessionActive = true;

                while (sessionActive) {
                    System.out.println("\n===== ATM BANKING =====");
                    System.out.println("1. Withdraw");
                    System.out.println("2. Deposit");
                    System.out.println("3. Check Balance");
                    System.out.println("4. Logout");

                    System.out.print("Enter your choice: ");
                    int atmChoice = getNum(sc);
                    if (atmChoice == -1) {
                        continue;
                    }

                    switch (atmChoice) {
                        case 1: {
                            System.out.print("Enter withdrawal amount: ");
                            double amount = getDouble(sc);
                            if (amount == -1) {
                                continue;
                            }

                            if (amount <= 0) {
                                System.out.println("Invalid withdrawal amount.");
                            } else if (amount > user.getBalance()) {
                                System.out.println("Insufficient account balance.");
                            } else if (amount > atm.getAtmBalance()) {
                                System.out.println("ATM has insufficient cash.");
                            } else if (atm.dispenseCash(amount)) {
                                user.withdraw(amount, "ATM");
                            }
                            break;
                        }
                        case 2: {
                            System.out.print("Enter deposit amount: ");
                            double amount = getDouble(sc);
                            if (amount == -1) {
                                continue;
                            }

                            user.deposit(amount, "ATM");
                            atm.loadCash(amount);
                            break;
                        }
                        case 3:
                            user.checkBalance();
                            break;
                        case 4:
                            sessionActive = false;
                            break;
                        default:
                            System.out.println("Invalid choice.");
                            break;
                    }
                }
                break;
            }
            case 2: {
                System.out.print("Enter username: ");
                String username = sc.nextLine();

                System.out.print("Enter password: ");
                String password = sc.nextLine();

                Account account = bank.findAccount(username);
                if (!(account instanceof User) || !account.getPassword().equals(password)) {
                    System.out.println("Invalid user credentials.");
                    return;
                }

                User user = (User) account;
                System.out.println("\nWelcome, " + user.getName());

                boolean sessionActive = true;
                while (sessionActive) {
                    System.out.println("\n===== INTERNET BANKING =====");
                    System.out.println("1. View ATM Transactions");
                    System.out.println("2. Logout");

                    System.out.print("Enter your choice: ");
                    int ibChoice = getNum(sc);
                    if (ibChoice == -1) {
                        continue;
                    }

                    switch (ibChoice) {
                        case 1: {
                            System.out.println("\n===== TRANSACTION HISTORY =====");
                            boolean found = false;

                            for (Transactions tx : user.getTransactionHistory()) {
                                if (tx.getBankingMode().equals("ATM")) {
                                    tx.displayTransaction();
                                    found = true;
                                }
                            }

                            if (!found) {
                                System.out.println("No transactions found.");
                            }
                            break;
                        }
                        case 2:
                            sessionActive = false;
                            break;
                        default:
                            System.out.println("Invalid choice.");
                            break;
                    }
                }
                break;
            }
            default:
                System.out.println("Invalid choice.");
                break;
        }
    }




    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        ATM atm = new ATM(100_000);

        bank.addAccount(new Admin("Super Admin", "superadmin", "admin123", true));

        while (true) {
            System.out.println("\n===== ATM BANKING SYSTEM =====");
            System.out.println("1. Admin Login\n2. User Login\n3. Exit");
            System.out.print("Enter your choice: ");

            int choice = getNum(sc);
            if (choice == -1) {
                continue;
            }

            switch (choice) {
                case 1:
                    adminLogin(sc, bank, atm);
                    break;
                case 2:
                    userLogin(sc, bank, atm);
                    break;
                case 3:
                    System.out.println("Thank you for using our ATM.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}
