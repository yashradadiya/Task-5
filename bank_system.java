import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Transaction class to record all banking operations
class Transaction {
    private String type;
    private double amount;
    private LocalDateTime timestamp;
    private double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] %s: $%.2f | Balance: $%.2f", 
            timestamp.format(formatter), type, amount, balanceAfter);
    }
}

// Abstract Account class demonstrating abstraction and encapsulation
abstract class Account {
    private String accountNumber;
    private String accountHolder;
    protected double balance;
    private List<Transaction> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add(new Transaction("OPENING DEPOSIT", initialDeposit, balance));
    }

    // Encapsulation - getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
        System.out.printf("Deposited $%.2f. New balance: $%.2f\n", amount, balance);
    }

    // Withdraw method with validation
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds!");
            return false;
        }
        balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAWAL", amount, balance));
        System.out.printf("Withdrew $%.2f. New balance: $%.2f\n", amount, balance);
        return true;
    }

    // Abstract method - must be implemented by subclasses
    public abstract void displayAccountInfo();

    // Display transaction history
    public void showTransactionHistory() {
        System.out.println("\n=== Transaction History ===");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
        System.out.println();
    }
}

// SavingsAccount class demonstrating inheritance
class SavingsAccount extends Account {
    private double interestRate;
    private static final double MIN_BALANCE = 100.0;

    public SavingsAccount(String accountNumber, String accountHolder, double initialDeposit, double interestRate) {
        super(accountNumber, accountHolder, initialDeposit);
        this.interestRate = interestRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < MIN_BALANCE) {
            System.out.printf("Cannot withdraw! Minimum balance of $%.2f must be maintained.\n", MIN_BALANCE);
            return false;
        }
        return super.withdraw(amount);
    }

    public void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.printf("Interest of $%.2f applied at %.2f%%. New balance: $%.2f\n", 
            interest, interestRate, balance);
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\n=== Savings Account Information ===");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Account Holder: " + getAccountHolder());
        System.out.printf("Balance: $%.2f\n", balance);
        System.out.printf("Interest Rate: %.2f%%\n", interestRate);
        System.out.printf("Minimum Balance: $%.2f\n", MIN_BALANCE);
    }
}

// CheckingAccount class demonstrating inheritance and polymorphism
class CheckingAccount extends Account {
    private double overdraftLimit;
    private static final double TRANSACTION_FEE = 1.50;

    public CheckingAccount(String accountNumber, String accountHolder, double initialDeposit, double overdraftLimit) {
        super(accountNumber, accountHolder, initialDeposit);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > balance + overdraftLimit) {
            System.out.println("Exceeds overdraft limit!");
            return false;
        }
        balance -= amount;
        if (balance < 0) {
            balance -= TRANSACTION_FEE;
            System.out.printf("Overdraft fee of $%.2f applied.\n", TRANSACTION_FEE);
        }
        System.out.printf("Withdrew $%.2f. New balance: $%.2f\n", amount, balance);
        return true;
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\n=== Checking Account Information ===");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Account Holder: " + getAccountHolder());
        System.out.printf("Balance: $%.2f\n", balance);
        System.out.printf("Overdraft Limit: $%.2f\n", overdraftLimit);
    }
}

// Bank class to manage multiple accounts
class BankSystem {
    private Map<String, Account> accounts;
    private int accountCounter;

    public BankSystem() {
        accounts = new HashMap<>();
        accountCounter = 1000;
    }

    public String createSavingsAccount(String name, double initialDeposit, double interestRate) {
        String accountNum = "SAV" + (++accountCounter);
        Account account = new SavingsAccount(accountNum, name, initialDeposit, interestRate);
        accounts.put(accountNum, account);
        System.out.println("Savings account created successfully! Account Number: " + accountNum);
        return accountNum;
    }

    public String createCheckingAccount(String name, double initialDeposit, double overdraftLimit) {
        String accountNum = "CHK" + (++accountCounter);
        Account account = new CheckingAccount(accountNum, name, initialDeposit, overdraftLimit);
        accounts.put(accountNum, account);
        System.out.println("Checking account created successfully! Account Number: " + accountNum);
        return accountNum;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void transfer(String fromAccount, String toAccount, double amount) {
        Account from = accounts.get(fromAccount);
        Account to = accounts.get(toAccount);

        if (from == null || to == null) {
            System.out.println("Invalid account number(s)!");
            return;
        }

        System.out.println("\nProcessing transfer...");
        if (from.withdraw(amount)) {
            to.deposit(amount);
            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed!");
        }
    }

    public void listAllAccounts() {
        System.out.println("\n=== All Bank Accounts ===");
        for (Account account : accounts.values()) {
            System.out.printf("%s - %s: $%.2f\n", 
                account.getAccountNumber(), 
                account.getAccountHolder(), 
                account.getBalance());
        }
        System.out.println();
    }
}

// Main class to demonstrate the banking system
public class Bank {
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        Scanner scanner = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("   WELCOME TO JAVA OOP BANKING SYSTEM");
        System.out.println("===========================================\n");

        // Create sample accounts
        String acc1 = bank.createSavingsAccount("John Doe", 1000.0, 3.5);
        String acc2 = bank.createCheckingAccount("Jane Smith", 500.0, 200.0);

        boolean running = true;
        while (running) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Display Account Info");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Apply Interest (Savings Only)");
            System.out.println("6. View Transaction History");
            System.out.println("7. List All Accounts");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    String accNum = scanner.nextLine();
                    Account acc = bank.getAccount(accNum);
                    if (acc != null) {
                        acc.displayAccountInfo();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 2:
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    acc = bank.getAccount(accNum);
                    if (acc != null) {
                        acc.deposit(depositAmount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    acc = bank.getAccount(accNum);
                    if (acc != null) {
                        acc.withdraw(withdrawAmount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter source account: ");
                    String fromAcc = scanner.nextLine();
                    System.out.print("Enter destination account: ");
                    String toAcc = scanner.nextLine();
                    System.out.print("Enter amount: ");
                    double transferAmount = scanner.nextDouble();
                    bank.transfer(fromAcc, toAcc, transferAmount);
                    break;

                case 5:
                    System.out.print("Enter savings account number: ");
                    accNum = scanner.nextLine();
                    acc = bank.getAccount(accNum);
                    if (acc instanceof SavingsAccount) {
                        ((SavingsAccount) acc).applyInterest();
                    } else {
                        System.out.println("Not a savings account!");
                    }
                    break;

                case 6:
                    System.out.print("Enter account number: ");
                    accNum = scanner.nextLine();
                    acc = bank.getAccount(accNum);
                    if (acc != null) {
                        acc.showTransactionHistory();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 7:
                    bank.listAllAccounts();
                    break;

                case 8:
                    running = false;
                    System.out.println("Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }
}