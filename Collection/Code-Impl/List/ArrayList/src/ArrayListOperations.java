import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListOperations{

    public static void main(String[] args) {

        ArrayList<String> products = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // 1. Add products
        products.add("Rice");
        products.add("Milk");
        products.add("Sugar");

        // 2. Display products
        System.out.println("Products: " + products);

        // 3. Get product using index
        System.out.println("First Product: " + products.get(0));

        // 4. Update product
        products.set(1, "Curd");
        System.out.println("After Update: " + products);

        // 5. Remove product
        products.remove("Sugar");
        System.out.println("After Remove: " + products);

        // 6. Check product availability
        System.out.println("Rice Available: " + products.contains("Rice"));

        // 7. Get size
        System.out.println("Total Products: " + products.size());

        // 8. Iterate products
        for (String product : products) {
            System.out.println(product);
        }

        // 9. Clear all products
        products.clear();
        System.out.println("After Clear: " + products);

        sc.close();
    }
}