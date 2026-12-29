import java.util.TreeSet;

public class TreeSetOperation {

    public static void main(String[] args) {

        TreeSet<Integer> prices = new TreeSet<>();

        // 1. Add product prices
        prices.add(1500);
        prices.add(500);
        prices.add(2500);
        prices.add(1000);
        prices.add(1500);

        System.out.println("Product Prices: " + prices);

        // 2. Get lowest price
        System.out.println("Lowest Price: " + prices.first());

        // 3. Get highest price
        System.out.println("Highest Price: " + prices.last());

        // 4. Get price below a given value
        System.out.println("Below 1500: " + prices.lower(1500));

        // 5. Get price above a given value
        System.out.println("Above 1500: " + prices.higher(1500));

        // 6. Get prices less than or equal to 1500
        System.out.println("Up to 1500: " + prices.headSet(1500, true));

        // 7. Get prices greater than or equal to 1000
        System.out.println("From 1000: " + prices.tailSet(1000, true));

        // 8. Remove a price
        prices.remove(1500);

        System.out.println("After Removal: " + prices);

        // 9. Display all prices
        for (Integer price : prices) {
            System.out.println(price);
        }
    }
}