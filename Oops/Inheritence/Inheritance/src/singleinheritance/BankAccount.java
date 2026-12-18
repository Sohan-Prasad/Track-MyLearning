package singleInheritance;

class BankAccount {

    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited");
    }

    void withdraw(double amount) {
        balance -= amount;
        System.out.println("Amount withdrawn");
    }
}