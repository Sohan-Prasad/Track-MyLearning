package runtime;

public class RuntimePolymorphism {
    public void runtimePolymorphism()
    {
        OrderService orderService = new OrderService();
        Order order;
        order = new DeliveryOrder();
        order.processOrder();

        order = new DineInOrder();
        order.processOrder();
    }
}
