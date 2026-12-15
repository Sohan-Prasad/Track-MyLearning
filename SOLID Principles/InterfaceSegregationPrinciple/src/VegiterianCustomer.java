public class VegiterianCustomer implements IVegMenu{

    @Override
    public void vegItem() {
        System.out.println("List of Veg Items");
    }


    @Override
    public void doOrder() {
        vegItem();
    }
}
