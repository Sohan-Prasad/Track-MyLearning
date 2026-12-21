//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();
        paymentService.processPayment(new PayPalPayment(),2000);
        paymentService.processPayment(new UpiPayment(),2000);
    }
}