import java.util.HashMap;

public class HashMapOperation {

    public static void main(String[] args) {

        HashMap<Integer, String> products = new HashMap<>();

        // 1. Add products
        products.put(101, "Laptop");
        products.put(102, "Mobile");
        products.put(103, "Headphones");

        System.out.println("Products: " + products);

        // 2. Get product using ID
        System.out.println("Product 101: " + products.get(101));

        // 3. Update product
        products.put(102, "Smartphone");

        System.out.println("After Update: " + products);

        // 4. Check product availability
        System.out.println("Product Exists: "
                + products.containsKey(101));

        // 5. Check value
        System.out.println("Laptop Exists: "
                + products.containsValue("Laptop"));

        // 6. Remove product
        products.remove(103);

        System.out.println("After Removal: " + products);

        // 7. Get total products
        System.out.println("Total Products: " + products.size());

        // 8. Display all products
        for (Integer id : products.keySet()) {
            System.out.println(id + " : " + products.get(id));
        }
    }
}