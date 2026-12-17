package multiLevelInheritance;

public class MultiLevelInheritance {
    public void getMultipleInheritanceAction()
    {
        ShippedOrder shippedOrder = new ShippedOrder();
        shippedOrder.createOrder();
        shippedOrder.processPayment();
        shippedOrder.shipOrder();
    }
}
