package Lesson_Six;

public class Main {
    public static void main(String[] args) {
        CreditCard card1 = new CreditCard("40817810000000000001", 1000.0);
        CreditCard card2 = new CreditCard("40817810000000000002", 2500.5);
        CreditCard card3 = new CreditCard("40817810000000000003", 5000.0);

        card1.deposit(500.0);
        card2.deposit(1500.0);
        card3.withdraw(1200.0);

        card1.printInfo();
        card2.printInfo();
        card3.printInfo();
    }
}

