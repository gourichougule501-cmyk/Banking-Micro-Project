package banking;

public class CurrentAccount extends BankAccount {
    public CurrentAccount(int accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    protected double getMinimumBalance() { return 1000; }

    @Override
    protected String getType() { return "Current"; }
}
