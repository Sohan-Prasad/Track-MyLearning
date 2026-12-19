//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("==============ENCAPSULATION===========");
        ShoppingCart cart = new ShoppingCart(500);

        cart.addItem(3);
        cart.removeItem(1);

        System.out.println("Quantity: " + cart.getQuantity());
        System.out.println("Total Price: " + cart.getTotalPrice());

    }
}