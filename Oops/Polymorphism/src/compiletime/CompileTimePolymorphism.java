package compiletime;

public class CompileTimePolymorphism {
    public void compileTimePolymorphism()
    {
        OrderService service = new OrderService();
        service.searchOrder(101);
        service.searchOrder(101, 501);
        service.searchOrder(101, 501, "DELIVERED");
    }
}
