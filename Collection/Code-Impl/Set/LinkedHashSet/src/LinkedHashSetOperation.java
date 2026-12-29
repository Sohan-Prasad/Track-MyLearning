import java.util.LinkedHashSet;

public class LinkedHashSetOperation {

    public static void main(String[] args) {

        LinkedHashSet<String> products = new LinkedHashSet<>();

        // 1. View products
        products.add("Laptop");
        products.add("Mobile");
        products.add("Headphones");
        products.add("Smart Watch");

        System.out.println("Recently Viewed: " + products);

        // 2. View an already visited product
        products.add("Laptop");

        System.out.println("After Duplicate: " + products);

        // 3. Check product availability
        System.out.println("Viewed Mobile? "
                + products.contains("Mobile"));

        // 4. Remove a product
        products.remove("Headphones");

        System.out.println("After Removing: " + products);

        // 5. Total viewed products
        System.out.println("Total Products: " + products.size());

        // 6. Display products in insertion order
        System.out.println("Recently Viewed Products:");

        for (String product : products) {
            System.out.println(product);
        }
    }
}