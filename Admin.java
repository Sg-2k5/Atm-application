public class Admin extends Account {

    private boolean superAdmin;

    public Admin(String name, String username,
                 String password, boolean superAdmin) {

        super(name, username, password);
        this.superAdmin = superAdmin;
    }

    public boolean isSuperAdmin() {
        return superAdmin;
    }

    @Override
    public void displayDashboard() {

        if (superAdmin) {
            System.out.println("\n===== SUPER ADMIN DASHBOARD =====");
            System.out.println("1. Create Admin");
            System.out.println("2. Create User");
            System.out.println("3. Deposit");
            System.out.println("4. Check ATM Balance");
            System.out.println("5. Logout");
        } else {
            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. Create User");
            System.out.println("2. Deposit");
            System.out.println("3. Check ATM Balance");
            System.out.println("4. Logout");
        }
    }
}