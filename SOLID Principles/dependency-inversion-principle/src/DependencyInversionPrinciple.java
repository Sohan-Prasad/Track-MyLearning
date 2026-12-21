//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PaymentProcessor payPal = new PaymentProcessor(new PayPalPayment());
        PaymentProcessor razerPay = new PaymentProcessor(new RazerPay());
        payPal.payment();
        razerPay.payment();
    }
}