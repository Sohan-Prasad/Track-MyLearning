package customexception;

public class OrderService {

    public void cancelOrder(String orderStatus)
            throws OrderCancellationException {

        if (orderStatus.equalsIgnoreCase("SHIPPED")) {

            throw new OrderCancellationException(
                    "Order cannot be cancelled because it is already shipped"
            );
        }

        if (orderStatus.equalsIgnoreCase("DELIVERED")) {

            throw new OrderCancellationException(
                    "Delivered orders cannot be cancelled"
            );
        }

        System.out.println("Order cancelled successfully");
    }
}
