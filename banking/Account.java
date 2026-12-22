package banking;

public interface Account {
    void deposit(double amount);
    boolean withdraw(double amount);
    double getBalance();
    void display();
}

