import banking.Account;
import banking.CurrentAccount;
import banking.SavingsAccount;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter holder name: ");
        String name = sc.nextLine();
        System.out.print("Account type (1-Savings, 2-Current): ");
        int type = sc.nextInt();
        double minimum = (type == 2) ? 1000 : 500;
        double opening;
        do {
            System.out.print("Opening balance (minimum " + minimum + "): ");
            opening = sc.nextDouble();
        } while (opening < minimum);

        // Interface reference holding a class object
        Account account = (type == 2)
                ? new CurrentAccount(number, name, opening)
                : new SavingsAccount(number, name, opening);

        int choice;
        do {
            System.out.println("\n1.Deposit 2.Withdraw 3.Check Balance 4.Details 5.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Amount: ");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Amount: ");
                    account.withdraw(sc.nextDouble());
                    break;
                case 3:
                    System.out.println("Balance: Rs. " + account.getBalance());
                    break;
                case 4:
                    account.display();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        sc.close();
    }
}
