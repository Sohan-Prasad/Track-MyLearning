package customexception;

public class OrderCancellationException extends Exception {

    public OrderCancellationException(String message) {
        super(message);
    }
}