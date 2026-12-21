import java.time.LocalDateTime;

public class CustomImmutableClass {
    public static void main(String[] args) {
        BankTransaction transaction = new BankTransaction("TXN101", "ACC12345", "ACC67890", 5000.00);
        System.out.println("Transaction ID: " + transaction.getTransactionId());
        System.out.println("Sender Account: " + transaction.getSenderAccount());
        System.out.println("Receiver Account: " + transaction.getReceiverAccount());
        System.out.println("Amount: " + transaction.getAmount());
    }
}
