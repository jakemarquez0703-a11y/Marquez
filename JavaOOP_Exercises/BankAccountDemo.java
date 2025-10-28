class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to account " + accountNumber);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from account " + accountNumber);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
}

class SavingsAccount extends BankAccount {
    private double interestRate; // As a percentage, e.g., 2.5 for 2.5%

    // Constructor
    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance, double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        this.interestRate = interestRate;
    }

    // Apply interest to the balance
    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("Applied interest: $" + String.format("%.2f", interest));
    }

    public double getInterestRate() { return interestRate; }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        // Create a BankAccount
        BankAccount acc1 = new BankAccount("123456", "Alice Johnson", 500.0);
        acc1.deposit(200);
        acc1.withdraw(100);
        System.out.println(acc1.getAccountHolderName() + "'s Balance: $" + acc1.getBalance());

        // Create a SavingsAccount
        SavingsAccount acc2 = new SavingsAccount("654321", "Bob Smith", 1000.0, 2.5);
        acc2.deposit(500);
        acc2.applyInterest();
        acc2.withdraw(200);
        System.out.println(acc2.getAccountHolderName() + "'s Savings Balance: $" + acc2.getBalance());
        System.out.println("Interest Rate: " + acc2.getInterestRate() + "%");
    }
}