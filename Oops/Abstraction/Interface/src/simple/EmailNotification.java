package simple;

public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println("Connecting to email server");

        System.out.println("Sending Email: " + message);
    }
}