public abstract class GroceryItem {

    protected String itemName;
    protected double price;
    protected int quantity;

    public GroceryItem(String itemName, double price, int quantity) {

        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayItem() {

        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    public abstract void validateStock();
}