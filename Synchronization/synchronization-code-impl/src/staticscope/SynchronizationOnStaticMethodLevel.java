package staticscope;

public class SynchronizationOnStaticMethodLevel {
    public void bankTransactionOperation()
    {
        Thread t1 = new Thread(
                () -> BankTransaction.updateTransactionCount(),
                "Customer-1"
        );

        Thread t2 = new Thread(
                () -> BankTransaction.updateTransactionCount(),
                "Customer-2"
        );

        Thread t3 = new Thread(
                () -> BankTransaction.updateTransactionCount(),
                "Customer-3"
        );

        t1.start();
        t2.start();
        t3.start();
    }
}
