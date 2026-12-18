package simple;

public class LedgerService {

    private final NotificationService notification;

    public LedgerService(NotificationService notification) {
        this.notification = notification;
    }

    public void updateLedger() {

        System.out.println("Customer ledger updated");

        notification.sendNotification(
                "Your grocery ledger has been updated"
        );
    }
}