import block.SynchronizationOnBlockScope;
import method.SynchronizationOnMethodLevel;
import staticscope.SynchronizationOnStaticMethodLevel;

public class SynchronizationDemo {
    public static void main(String[] args) {
        System.out.println("========SYNC ON BLOCK SCOPE=========");
        SynchronizationOnBlockScope blockScope = new SynchronizationOnBlockScope();
        blockScope.railwayBooking();

        System.out.println("========SYNC ON METHOD SCOPE=========");
        SynchronizationOnMethodLevel methodLevel = new SynchronizationOnMethodLevel();
        methodLevel.accountOperation();

        System.out.println("========SYNC ON STATIC LEVEL SCOPE=========");
        SynchronizationOnStaticMethodLevel staticMethodLevel = new SynchronizationOnStaticMethodLevel();
        staticMethodLevel.bankTransactionOperation();
    }
}
