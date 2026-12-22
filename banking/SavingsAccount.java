package banking;

public class SavingsAccount extends BankAccount {
    public SavingsAccount(int accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    protected double getMinimumBalance() { return 500; }

    @Override
    protected String getType() { return "Savings"; }
}
