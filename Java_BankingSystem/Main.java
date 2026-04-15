import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> usernames = new ArrayList<>();
        ArrayList<String> passwords = new ArrayList<>();
        ArrayList<Double> balances = new ArrayList<>();

        ArrayList<ArrayList<String>> transactions = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter username: ");
                String user = sc.next();

                System.out.print("Enter password: ");
                String pass = sc.next();

                usernames.add(user);
                passwords.add(pass);
                balances.add(0.0);

                transactions.add(new ArrayList<>());

                System.out.println("Account created successfully!");
            }
            else if (choice == 2) {
                System.out.print("Enter username: ");
                String user = sc.next();

                System.out.print("Enter password: ");
                String pass = sc.next();

                int index = -1;

                for (int i = 0; i < usernames.size(); i++) {
                    if (usernames.get(i).equals(user) && passwords.get(i).equals(pass)) {
                        index = i;
                        break;
                    }
                }
                if (index == -1) {
                    System.out.println("Invalid login!");
                } else {
                    System.out.println("Login successful!");

                    while (true) {
                        System.out.println("\n1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Transaction History");
                        System.out.println("5. Logout");
                        System.out.print("Enter choice: ");

                        int ch = sc.nextInt();

                        if (ch == 1) {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();

                            balances.set(index, balances.get(index) + amt);

                            transactions.get(index).add("Deposited " + amt);

                            System.out.println("Money deposited!");
                        }
                        else if (ch == 2) {
                            System.out.print("Enter amount: ");
                            double amt = sc.nextDouble();

                            if (balances.get(index) < amt) {
                                System.out.println("Not enough balance!");
                            } else {
                                balances.set(index, balances.get(index) - amt);

                                transactions.get(index).add("Withdrawn " + amt);

                                System.out.println("Money withdrawn!");
                            }
                        }

                        else if (ch == 3) {
                            System.out.println("Balance: " + balances.get(index));
                        }
                        else if (ch == 4) {
                            System.out.println("Transaction History:");

                            if (transactions.get(index).isEmpty()) {
                                System.out.println("No transactions yet.");
                            } else {
                                for (String t : transactions.get(index)) {
                                    System.out.println(t);
                                }
                            }
                        }
                        else {
                            System.out.println("Logged out.");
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