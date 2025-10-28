import java.util.ArrayList;

// Account class to store account details
class Account {
    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String accountNumber, String customerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to " + accountNumber);
        } else {
            System.out.println("Amount must be greater than zero.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from " + accountNumber);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
                ", Customer Name: " + customerName +
                ", Balance: $" + balance;
    }
}

// Bank class to manage accounts
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Added account: " + account.getAccountNumber());
    }

    // Remove account by account number
    public void removeAccount(String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                System.out.println("Removed account: " + accounts.get(i).getAccountNumber());
                accounts.remove(i);
                return;
            }
        }
        System.out.println("Account not found: " + accountNumber);
    }

    // Deposit money
    public void depositToAccount(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    // Withdraw money
    public void withdrawFromAccount(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    // Find account by account number
    private Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    // Display all accounts
    public void displayAccounts() {
        System.out.println("Accounts in bank:");
        for (Account a : accounts) {
            System.out.println("  - " + a);
        }
        if (accounts.isEmpty()) {
            System.out.println("  (No accounts in bank)");
        }
    }
}

public class BankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        Account acc1 = new Account("1001", "Alice", 500.0);
        Account acc2 = new Account("1002", "Bob", 1000.0);

        // Add accounts
        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Display accounts
        bank.displayAccounts();

        // Deposit and withdraw
        bank.depositToAccount("1001", 200.0);
        bank.withdrawFromAccount("1002", 150.0);

        // Display accounts again
        bank.displayAccounts();

        // Remove an account
        bank.removeAccount("1001");

        // Display accounts one last time
        bank.displayAccounts();
    }
}