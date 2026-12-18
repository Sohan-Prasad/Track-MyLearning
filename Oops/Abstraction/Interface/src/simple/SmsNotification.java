package simple;

public class SmsNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println("Connecting to SMS provider");

        System.out.println("Sending SMS: " + message);
    }
}