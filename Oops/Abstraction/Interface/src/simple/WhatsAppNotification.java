package simple;

public class WhatsAppNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println("Connecting to WhatsApp API");

        System.out.println("Sending WhatsApp: " + message);
    }
}