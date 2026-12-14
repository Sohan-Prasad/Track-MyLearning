public interface OrderPayment {
    String getMethodName();
    void recordPayment(double amount);
}