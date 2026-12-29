import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapOperation {
    public static void main(String[] args) {

        // Creating a shopping cart
        LinkedHashMap<Integer, String> cart = new LinkedHashMap<>();

        // Adding products
        cart.put(101, "Laptop");
        cart.put(102, "Mouse");
        cart.put(103, "Keyboard");
        cart.put(104, "Headphones");

        // Display products
        System.out.println("Shopping Cart: " + cart);

        // Access a product
        System.out.println("Product 102: " + cart.get(102));

        // Updating an existing product
        cart.put(102, "Wireless Mouse");

        // Check whether product exists
        System.out.println("Contains product 103: " + cart.containsKey(103));

        // Remove a product
        cart.remove(104);

        // Display final cart in insertion order
        System.out.println("\nFinal Shopping Cart:");

        for (Map.Entry<Integer, String> entry : cart.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}