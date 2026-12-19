package runtime;
class PickupOrder implements Order {

    @Override
    public void processOrder() {
        System.out.println(
                "Preparing food for customer pickup"
        );
    }
}
