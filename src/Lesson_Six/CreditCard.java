package Lesson_Six;

public class CreditCard {
    private String accountNumber;
    private double balance;

    public CreditCard(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Недостаточно средств или некорректная сумма для счета: " + accountNumber);
        }
    }

    public void printInfo() {
        System.out.println("Номер счета: " + accountNumber + ", Текущая сумма: " + balance);
    }
}
