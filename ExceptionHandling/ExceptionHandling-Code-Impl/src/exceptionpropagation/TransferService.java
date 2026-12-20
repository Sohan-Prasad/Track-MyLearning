package exceptionpropagation;

public class TransferService {

    AccountRepository repository = new AccountRepository();

    public void transferMoney(int accountNumber)
            throws AccountNotFoundException {

        System.out.println("Processing money transfer...");

        repository.findAccount(accountNumber);

        System.out.println("Money transferred successfully");
    }
}