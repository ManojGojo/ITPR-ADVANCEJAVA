// Save as BankApp.java
import java.util.Scanner;

public class Bankapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount(1000.00); // initial balance

        System.out.println("Welcome to Simple Bank");
        boolean running = true;
        while (running) {
            System.out.println("\nCurrent balance: " + String.format("%.2f", account.getBalance()));
            System.out.println("Choose: 1) Deposit  2) Withdraw  3) Exit");
            System.out.print("Enter option: ");
            String opt = scanner.nextLine().trim();

            try {
                switch (opt) {
                    case "1":
                        System.out.print("Enter amount to deposit: ");
                        double dep = parsePositiveAmount(scanner.nextLine());
                        account.deposit(dep);
                        System.out.printf("Deposited %.2f%n", dep);
                        break;
                    case "2":
                        System.out.print("Enter amount to withdraw: ");
                        double w = parsePositiveAmount(scanner.nextLine());
                        account.withdraw(w);
                        System.out.printf("Withdrew %.2f%n", w);
                        break;
                    case "3":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, or 3.");
                }
            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a positive numeric amount.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid amount: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        System.out.println("Thank you for using Simple Bank. Final balance: " + String.format("%.2f", account.getBalance()));
        scanner.close();
    }

    private static double parsePositiveAmount(String s) {
        s = s.trim();
        double val = Double.parseDouble(s);
        if (val <= 0) throw new IllegalArgumentException("Amount must be positive.");
        return val;
    }
}

class BankAccount {
    private double balance;

    public BankAccount() {
        this(0.0);
    }

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("Initial balance cannot be negative.");
        this.balance = initialBalance;
    }

    public synchronized double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
    }

    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (amount > balance) {
            throw new InsufficientFundsException(
                String.format("Attempted to withdraw %.2f but current balance is %.2f", amount, balance)
            );
        }
        balance -= amount;
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}