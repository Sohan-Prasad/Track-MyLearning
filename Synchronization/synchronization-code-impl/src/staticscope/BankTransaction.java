package staticscope;
public class BankTransaction {

    private static int transactionCount = 0;

    public static synchronized void updateTransactionCount() {

        transactionCount++;

        System.out.println(
                Thread.currentThread().getName()
                        + " Transaction Count: "
                        + transactionCount
        );
    }
}