public class CashOnDeliveryProcessor implements OrderPayment {
    @Override
    public String getMethodName() {
        return "Cash on Delivery (COD)";
    }

    @Override
    public void recordPayment(double amount) {
        validateAmount(amount);
        System.out.printf("Recorded COD order of $%.2f (to be collected upon delivery).%n", amount);
    }

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }
}