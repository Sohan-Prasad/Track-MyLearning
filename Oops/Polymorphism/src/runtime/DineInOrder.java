package runtime;
class DineInOrder implements Order {

    @Override
    public void processOrder() {
        System.out.println(
                "Preparing food for dine-in customer"
        );
    }
}