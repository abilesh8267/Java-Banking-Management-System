
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

interface BankOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void checkBalance();
    void showTransactions();
}

class Transaction {
    private String type;
    private double amount;
    private String date;

    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );
    }

    public String toString() {
        return type + " | Rs. " + amount + " | " + date;
    }
}

abstract class BankAccount implements BankOperations {
    private String accountNumber;
    private String accountHolder;
    protected double balance;
    private ArrayList<Transaction> history;

    BankAccount(String accountNumber, String accountHolder,
                double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
            return;
        }

        balance += amount;
        history.add(new Transaction("Deposit", amount));
        System.out.println("Deposit successful!");
    }

    public abstract void withdraw(double amount);

    public void checkBalance() {
        System.out.println("Current Balance: Rs. " + balance);
    }

    public void showTransactions() {
        System.out.println("\nTransaction History:");

        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : history) {
            System.out.println(transaction);
        }
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(String accountNumber, String accountHolder,
                   double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   JAVA BANKING MANAGEMENT");
        System.out.println("================================");

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        BankAccount account =
            new SavingsAccount(accNo, name, 1000.0);

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Account Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Enter a valid menu number.");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    if (sc.hasNextDouble()) {
                        account.deposit(sc.nextDouble());
                    } else {
                        System.out.println("Invalid amount.");
                        sc.next();
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    if (sc.hasNextDouble()) {
                        account.withdraw(sc.nextDouble());
                    } else {
                        System.out.println("Invalid amount.");
                        sc.next();
                    }
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    account.showTransactions();
                    break;

                case 5:
                    System.out.println("Account Number: "
                        + account.getAccountNumber());
                    System.out.println("Account Holder: "
                        + account.getAccountHolder());
                    account.checkBalance();
                    break;

                case 6:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
