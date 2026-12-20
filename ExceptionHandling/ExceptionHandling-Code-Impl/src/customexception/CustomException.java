package customexception;

public class CustomException {
    public void customExceptionAction()
    {
        OrderService service = new OrderService();

        try {
            service.cancelOrder("SHIPPED");

        } catch (OrderCancellationException e) {

            System.out.println("Cancellation Failed: " + e.getMessage());
        }
    }
}
