
class ShoppingCart {

    private int quantity;
    private double price;

    public ShoppingCart(double price) {
        this.price = price;
        this.quantity = 0;
    }

    public void addItem(int quantity) {
        if (quantity > 0) {
            this.quantity += quantity;
        }
    }

    public void removeItem(int quantity) {
        if (quantity > 0 && quantity <= this.quantity) {
            this.quantity -= quantity;
        }
    }

    public double getTotalPrice() {
        return quantity * price;
    }

    public int getQuantity() {
        return quantity;
    }
}