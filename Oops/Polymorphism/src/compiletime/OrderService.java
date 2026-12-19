package compiletime;

class OrderService {

    void searchOrder(int orderId) {
        System.out.println("Searching order ID: " + orderId);
    }
    void searchOrder(int orderId, int customerId) {
        System.out.println("Searching order: " + orderId + " for customer: " + customerId);
    }
    void searchOrder(int orderId, int customerId, String status) {
        System.out.println("Searching order: " + orderId + ", Customer: " + customerId + ", Status: " + status);
    }
}