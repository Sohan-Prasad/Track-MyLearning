public class CreditCardProcessor implements OnlinePayment {
    @Override
    public String getMethodName() {
        return "Credit Card (Online)";
    }
    @Override
    public void processOnlinePayment(double amount) {
        validateAmount(amount);
        System.out.printf("Charging $%.2f via online payment gateway... Approved.%n", amount);
    }
    @Override
    public void recordPayment(double amount) {
        validateAmount(amount);
        System.out.printf("Recorded online payment of $%.2f in order ledger.%n", amount);
    }
    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }
}