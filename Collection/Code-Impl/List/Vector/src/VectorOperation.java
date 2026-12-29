import java.util.Vector;

class GroceryShop {

    Vector<Integer> stock = new Vector<>();

    // Add stock
    public void addStock(int quantity) {
        stock.add(quantity);
        System.out.println(Thread.currentThread().getName()
                + " added " + quantity);
    }

    // Display stock
    public void displayStock() {
        System.out.println(Thread.currentThread().getName()
                + " Stock: " + stock);
    }
}

public class VectorOperation {

    public static void main(String[] args) throws InterruptedException {

        GroceryShop shop = new GroceryShop();

        // Employee 1
        Thread employee1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                shop.addStock(100);
            }
        }, "Employee-1");

        // Employee 2
        Thread employee2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                shop.addStock(50);
            }
        }, "Employee-2");

        employee1.start();
        employee2.start();

        employee1.join();
        employee2.join();

        System.out.println("\nFinal Stock:");
        shop.displayStock();

        System.out.println("Total Entries: " + shop.stock.size());
    }
}