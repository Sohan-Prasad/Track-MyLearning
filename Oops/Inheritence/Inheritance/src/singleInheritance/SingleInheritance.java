package singleInheritance;

public class SingleInheritance {
    public void getSingleInheritanceAction()
    {
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit(1000);
        bankAccount.withdraw(230);
        BankAccount savings = new SavingsAccount();
        savings.withdraw(1000);
    }
}
