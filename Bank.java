
import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added successfully!");
    }

    public Account findAccount(String username) {

        for (Account account : accounts) {

            if (account.getUsername().equals(username)) {
                return account;
            }
        }

        return null;
    }

    public User findUserByCardNumber(String cardNumber) {

        for (Account account : accounts) {

            if (account instanceof User) {

                User user = (User) account;

                if (user.getCardNumber().equals(cardNumber)) {
                    return user;
                }
            }
        }

        return null;
    }

    
}