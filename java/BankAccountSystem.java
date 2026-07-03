import java.util.*;

class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}

class Account {
    int accountNumber;
    String holderName;
    double balance;
    List<String> transactionHistory = new ArrayList<>();

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        transactionHistory.add("Account opened with balance: " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
    }

    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance for withdrawal of " + amount);
        }
        balance -= amount;
        transactionHistory.add("Withdrew: " + amount);
    }

    void display() {
        System.out.printf("%-10d %-15s %-10.2f%n", accountNumber, holderName, balance);
    }
}

public class BankAccountSystem {
    private static Map<Integer, Account> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> openAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> checkBalance();
                case 5 -> printHistory();
                case 6 -> viewAllAccounts();
                case 7 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 7);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Bank Account System =====");
        System.out.println("1. Open Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. Transaction History");
        System.out.println("6. View All Accounts");
        System.out.println("7. Exit");
    }

    private static void openAccount() {
        int accNum = readInt("Enter Account Number: ");
        sc.nextLine();
        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();
        double initial = readDouble("Enter Initial Deposit: ");
        accounts.put(accNum, new Account(accNum, name, initial));
        System.out.println("Account opened successfully.");
    }

    private static void deposit() {
        Account acc = findAccount();
        if (acc == null) return;
        double amount = readDouble("Enter deposit amount: ");
        acc.deposit(amount);
        System.out.println("Deposit successful. New balance: " + acc.balance);
    }

    private static void withdraw() {
        Account acc = findAccount();
        if (acc == null) return;
        double amount = readDouble("Enter withdrawal amount: ");
        try {
            acc.withdraw(amount);
            System.out.println("Withdrawal successful. New balance: " + acc.balance);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void checkBalance() {
        Account acc = findAccount();
        if (acc != null) System.out.println("Balance: " + acc.balance);
    }

    private static void printHistory() {
        Account acc = findAccount();
        if (acc == null) return;
        System.out.println("Transaction History for account " + acc.accountNumber + ":");
        acc.transactionHistory.forEach(System.out::println);
    }

    private static void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.printf("%-10s %-15s %-10s%n", "AccNum", "Holder", "Balance");
        accounts.values().forEach(Account::display);
    }

    private static Account findAccount() {
        int accNum = readInt("Enter Account Number: ");
        Account acc = accounts.get(accNum);
        if (acc == null) System.out.println("Account not found.");
        return acc;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            sc.next();
        }
        return sc.nextInt();
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input. " + prompt);
            sc.next();
        }
        return sc.nextDouble();
    }
}
