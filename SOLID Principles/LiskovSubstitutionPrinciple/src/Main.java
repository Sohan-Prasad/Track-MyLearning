//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService();
        String[] orderIds = {"ORD-101", "ORD-102", "ORD-103", "ORD-104"};
        OrderPayment[] payments = {
                new CreditCardProcessor(),
                new CashOnDeliveryProcessor(),
                new CreditCardProcessor(),
                new CashOnDeliveryProcessor()
        };
        double[] amounts = {120.00, 45.50, 89.99, 30.00};

        System.out.println("=== Static Order Checkout (LSP + ISP Demo) ===");
        for (int i = 0; i < orderIds.length; i++) {
            System.out.println("\nOrder " + orderIds[i] + " | Method: " + payments[i].getMethodName());
            try {
                checkoutService.completeOrder(payments[i], amounts[i]);
            } catch (IllegalArgumentException ex) {
                System.out.println("Error processing " + orderIds[i] + ": " + ex.getMessage());
            }
        }
    }
}