import java.util.ArrayList;
import java.util.Scanner;
interface BankOperations {
    void deposit(double amount);
    void withdraw(double amount) throws InsufficientBalanceException;
}
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}
abstract class Account implements BankOperations {
    private int accountNo;
    private String holderName;
    protected double balance;
    Account(int accountNo, String holderName, double balance) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
    }
    int getAccountNo() {
        return accountNo;
    }
    String getHolderName() {
        return holderName;
    }
    void setHolderName(String name) {
        holderName = name;
    }
    double getBalance() {
        return balance;
    }
    abstract void calculateInterest();
    void display() {
        System.out.println("Account No: " + accountNo +
                ", Name: " + holderName +
                ", Balance: " + balance);
    }
}
class SavingsAccount extends Account {
    SavingsAccount(int accNo, String name, double bal) {
        super(accNo, name, bal);
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance)
            throw new InsufficientBalanceException("Insufficient balance");
        balance -= amount;
    }
    void calculateInterest() {
        balance += balance * 0.04;
    }
}
class CurrentAccount extends Account {
    CurrentAccount(int accNo, String name, double bal) {
        super(accNo, name, bal);
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (balance - amount < 500)
            throw new InsufficientBalanceException("Minimum balance must be 500");
        balance -= amount;
    }
    void calculateInterest() {
    }
}
public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();
        int accountCounter = 100;
        boolean run = true;
        while (run) {
            System.out.println("\n===== CODINGAL BANK =====");
            System.out.println("1. Open Savings Account");
            System.out.println("2. Open Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Change Account Holder Name");
            System.out.println("7. Display All Accounts");
            System.out.println("8. Exit");
            System.out.print("Enter option: ");
            int option = sc.nextInt();
            sc.nextLine();
            try {
                switch (option) {
                    case 1:
                        System.out.print("Enter name: ");
                        String sName = sc.nextLine();
                        System.out.print("Enter opening balance: ");
                        double sBal = sc.nextDouble();
                        accounts.add(new SavingsAccount(accountCounter++, sName, sBal));
                        System.out.println("Savings Account Created Successfully");
                        break;
                    case 2:
                        System.out.print("Enter name: ");
                        String cName = sc.nextLine();
                        System.out.print("Enter opening balance: ");
                        double cBal = sc.nextDouble();
                        accounts.add(new CurrentAccount(accountCounter++, cName, cBal));
                        System.out.println("Current Account Created Successfully");
                        break;
                    case 3:
                        Account acc = getAccount(accounts, sc);
                        System.out.print("Enter amount: ");
                        acc.deposit(sc.nextDouble());
                        System.out.println("Deposit Successful");
                        break;
                    case 4:
                        acc = getAccount(accounts, sc);
                        System.out.print("Enter amount: ");
                        acc.withdraw(sc.nextDouble());
                        System.out.println("Withdrawal Successful");
                        break;
                    case 5:
                        acc = getAccount(accounts, sc);
                        System.out.println("Balance: " + acc.getBalance());
                        break;
                    case 6:
                        acc = getAccount(accounts, sc);
                        System.out.print("Enter new name: ");
                        acc.setHolderName(sc.nextLine());
                        System.out.println("Name Updated Successfully");
                        break;
                    case 7:
                        accounts.forEach(a -> a.display());
                        break;
                    case 8:
                        run = false;
                        System.out.println("Thank you! Developed by Shiza");
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
    static Account getAccount(ArrayList<Account> accounts, Scanner sc) {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        for (Account a : accounts) {
            if (a.getAccountNo() == accNo)
                return a;
        }
        throw new RuntimeException("Account not found");
    }
}