public class CheckoutService {
    public void completeOrder(OrderPayment payment, double amount) {
        if (payment == null) {
            throw new IllegalArgumentException("Payment method cannot be null.");
        }

        payment.recordPayment(amount);
    }
}