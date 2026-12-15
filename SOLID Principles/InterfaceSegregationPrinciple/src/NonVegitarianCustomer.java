public class NonVegitarianCustomer implements INonVegMenu {

    @Override
    public void nonVegItems() {
        System.out.println("Non-Veg Items");
    }

    @Override
    public void doOrder() {
        nonVegItems();
    }
}
