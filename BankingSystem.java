import java.util.Scanner;

public class BankingSystem {

    private final String accountName;
    private double balance;

    private static final double DAILY_LIMIT = 500;
    private double totalWithdrawn = 0;

    // Constructor
    public BankingSystem(String accountName, double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid initial balance.");
        }

        this.accountName = accountName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount.");
        }

        if (!Double.isFinite(balance + amount)) {
            throw new IllegalArgumentException("Balance limit exceeded.");
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount.");
        }

        // Check cumulative withdrawal limit
        if (totalWithdrawn + amount > DAILY_LIMIT) {
            throw new IllegalArgumentException(
                "Daily withdrawal limit exceeded.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance -= amount;
        totalWithdrawn += amount;
    }

    public double getBalance() {
        return balance;
    }

    public void displayAccount() {
        System.out.println("Account Name: " + accountName);
        System.out.printf("Balance: %.2f%n", balance);
    }

    public static void displayMenu() {
        System.out.println("\n===== BANKING SYSTEM =====");
        System.out.println("1. Display Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BankingSystem account = new BankingSystem("John", 1000);

        int choice = 0;

        do {
            displayMenu();

            if (!scanner.hasNextInt()) {
                if (!scanner.hasNext()) {
                    break;
                }

                System.out.println("Invalid input.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        account.displayAccount();
                        break;

                    case 2:
                    case 3:
                        System.out.print("Enter amount: ");

                        if (!scanner.hasNextDouble()) {
                            if (!scanner.hasNext()) {
                                choice = 4;
                                break;
                            }

                            System.out.println("Invalid amount.");
                            scanner.next();
                            break;
                        }

                        double amount = scanner.nextDouble();

                        if (choice == 2) {
                            account.deposit(amount);
                            System.out.println("Deposit successful!");
                        } else {
                            account.withdraw(amount);
                            System.out.println("Withdrawal successful!");
                        }

                        System.out.printf("New Balance: %.2f%n",
                                account.getBalance());
                        break;

                    case 4:
                        System.out.println("Thank you for banking!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }

        } while (choice != 4);

        scanner.close();
    }
}