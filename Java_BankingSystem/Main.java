import java.util.*;
class Account {
    private String username;
    private String password;
    private double balance;
    private ArrayList<String> transactions;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }
    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String pass) {
        return password.equals(pass);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amt) {
        if (amt > 0) {
            balance += amt;
            transactions.add("Deposited: " + amt);
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amt) {
        if (amt > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amt;
            transactions.add("Withdrawn: " + amt);
            System.out.println("Withdrawal successful");
        }
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    public void showType() {
        System.out.println("General Account");
    }
}

class SavingsAccount extends Account {
    public SavingsAccount(String u, String p) {
        super(u, p);
    }

    public void showType() {
        System.out.println("Savings Account");
    }
}

class CurrentAccount extends Account {
    public CurrentAccount(String u, String p) {
        super(u, p);
    }

    public void showType() {
        System.out.println("Current Account");
    }
}

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Account> users = new HashMap<>();

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Type (savings/current): ");
                String type = sc.next();

                System.out.print("Username: ");
                String user = sc.next();

                System.out.print("Password: ");
                String pass = sc.next();

                if (users.containsKey(user)) {
                    System.out.println("User already exists");
                } else {
                    if (type.equalsIgnoreCase("savings")) {
                        users.put(user, new SavingsAccount(user, pass));
                    } else {
                        users.put(user, new CurrentAccount(user, pass));
                    }
                    System.out.println("Account created");
                }
            }

            else if (choice == 2) {
                System.out.print("Username: ");
                String user = sc.next();

                System.out.print("Password: ");
                String pass = sc.next();

                Account acc = users.get(user);

                if (acc == null || !acc.checkPassword(pass)) {
                    System.out.println("Invalid login");
                } else {
                    System.out.println("Login successful");
                    acc.showType();

                    while (true) {
                        System.out.println("\n1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Balance");
                        System.out.println("4. Transactions");
                        System.out.println("5. Logout");

                        int ch = sc.nextInt();

                        if (ch == 1) {
                            System.out.print("Amount: ");
                            acc.deposit(sc.nextDouble());
                        }
                        else if (ch == 2) {
                            System.out.print("Amount: ");
                            acc.withdraw(sc.nextDouble());
                        }
                        else if (ch == 3) {
                            System.out.println("Balance: " + acc.getBalance());
                        }
                        else if (ch == 4) {
                            acc.showTransactions();
                        }
                        else {
                            System.out.println("Logged out");
                            break;
                        }
                    }
                }
            }

            else {
                System.out.println("Thank you!");
                break;
            }
        }

        sc.close();
    }
}
