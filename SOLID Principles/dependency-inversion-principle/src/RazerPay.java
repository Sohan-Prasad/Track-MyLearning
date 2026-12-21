public class RazerPay implements Payment{
    @Override
    public void pay() {
        System.out.println("Make payment through, "+this.getClass().getSimpleName());
    }
}
