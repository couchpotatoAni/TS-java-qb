//Create a class BankAccount with attributes accountNumber and balance, and methods
//deposit and withdraw. Use encapsulation

class BankAccount {
    private String accountNumber;
    private double balance;
    public BankAccount(String accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}
public class m3_q1 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("ACC12345", 5000);
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Initial Balance: " + acc.getBalance());
        acc.deposit(2000);
        acc.withdraw(1500);
        System.out.println("Final Balance: " + acc.getBalance());
    }

}
