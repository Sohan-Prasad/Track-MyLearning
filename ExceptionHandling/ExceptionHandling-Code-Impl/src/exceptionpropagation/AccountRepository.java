package exceptionpropagation;

public class AccountRepository {

    public void findAccount(int accountNumber)
            throws AccountNotFoundException {

        if (accountNumber != 101) {
            throw new AccountNotFoundException(
                    "Account not found: " + accountNumber
            );
        }

        System.out.println("Account found successfully");
    }
}