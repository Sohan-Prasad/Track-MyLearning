public class ExpirableItem extends GroceryItem {

    public ExpirableItem(String itemName, double price,int quantity) {

        super(itemName, price, quantity);
    }

    @Override
    public void validateStock() {

        System.out.println("Checking expiry date");
    }
}