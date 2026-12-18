public class PayPalPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Make payment through, "+this.getClass().getSimpleName());
    }
}
