import java.util.ArrayDeque;

public class ArrayDequeOperation{

    public static void main(String[] args) {

        ArrayDeque<String> orders = new ArrayDeque<>();

        // 1. Add orders at the end
        orders.addLast("Order-101");
        orders.addLast("Order-102");
        orders.addLast("Order-103");

        System.out.println("Orders: " + orders);

        // 2. Add urgent order at beginning
        orders.addFirst("Urgent-Order");

        System.out.println("After Urgent Order: " + orders);

        // 3. Process first order
        System.out.println("Processing: " + orders.removeFirst());

        // 4. Process last order
        System.out.println("Processing Last: " + orders.removeLast());

        // 5. Check first order
        System.out.println("Next Order: " + orders.peekFirst());

        // 6. Check last order
        System.out.println("Last Order: " + orders.peekLast());

        // 7. Check whether a particular order exists
        System.out.println("Order Available: "
                + orders.contains("Order-102"));

        // 8. Display remaining orders
        System.out.println("Remaining Orders: " + orders);
    }
}