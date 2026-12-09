
import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;

    public BankAccount(String accountHolder, int accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = Math.max(0, initialDeposit);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited ₹%.2f successfully.%n", amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("Withdrew ₹%.2f successfully.%n", amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void displayDetails() {
        System.out.println("\n--- Account Summary ---");
        System.out.println("Bank: Codingal Banking Services");
        System.out.println("Holder: " + accountHolder);
        System.out.println("Account No: " + accountNumber);
        System.out.printf("Current Balance: ₹%.2f%n", balance);
    }
}

public class acp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to Codingal Banking Services ===");
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        System.out.print("Enter Initial Deposit: ");
        double deposit = sc.nextDouble();

        BankAccount account = new BankAccount(name, accNo, deposit);
        int choice;

        do {
            System.out.println("\n1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance & Details");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(sc.nextDouble());
                }
                case 2 -> {
                    System.out.print("Enter amount to withdraw: ");
                    account.withdraw(sc.nextDouble());
                }
                case 3 -> account.displayDetails();
                case 4 -> System.out.println("Thank you for banking with Codingal Banking Services!");
                default -> System.out.println("Invalid option. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}