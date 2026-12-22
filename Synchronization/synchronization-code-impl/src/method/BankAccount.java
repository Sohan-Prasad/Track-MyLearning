package entity;

public class BankAccount {

    private int balance = 10000;

    public synchronized void withdraw(int amount) {

        if (balance >= amount) {
            System.out.println(
                    Thread.currentThread().getName()
                            + " is withdrawing " + amount
            );

            balance -= amount;

            System.out.println(
                    "Remaining Balance: " + balance
            );
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}
