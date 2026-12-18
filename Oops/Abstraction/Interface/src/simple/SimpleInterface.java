package simple;

public class SimpleInterface {

    public void simpleInterfaceAction()
    {
        NotificationService smsNotification = new SmsNotification();
        LedgerService ledger = new LedgerService(smsNotification);
        ledger.updateLedger();

        NotificationService emailNotification = new EmailNotification();
        LedgerService ledgerService = new LedgerService(emailNotification);
        ledgerService.updateLedger();


    }
}
