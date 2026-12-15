public class PaymentProcessor {
    private final Payment payment;

    public PaymentProcessor(Payment payment) {
        this.payment= payment;
    }

    public void payment()
    {
        payment.pay();
    }

}
