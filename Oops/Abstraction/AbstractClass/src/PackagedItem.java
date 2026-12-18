public class PackagedItem extends GroceryItem {

    public PackagedItem(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    @Override
    public void validateStock() {
        System.out.println("Checking batch number");
    }
}