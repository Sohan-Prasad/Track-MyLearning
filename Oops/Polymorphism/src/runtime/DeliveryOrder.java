package runtime;

class DeliveryOrder implements Order {

    @Override
    public void processOrder() {
        System.out.println(
                "Preparing food and assigning delivery partner"
        );
    }
}
