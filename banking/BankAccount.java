package banking;

public abstract class BankAccount implements Account {
    // Encapsulation: data is private and changed only through methods
    private final int accountNumber;
    private final String holderName;
    private double balance;

    public BankAccount(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }

    @Override
    public double getBalance() { return balance; }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: Rs. " + amount);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < getMinimumBalance()) {
            System.out.println("Withdrawal failed: invalid amount or insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawn: Rs. " + amount);
        return true;
    }

    protected abstract double getMinimumBalance();
    protected abstract String getType();

    @Override
    public void display() {
        System.out.println("Account No : " + accountNumber);
        System.out.println("Name       : " + holderName);
        System.out.println("Type       : " + getType());
        System.out.println("Balance    : Rs. " + balance);
    }
}
