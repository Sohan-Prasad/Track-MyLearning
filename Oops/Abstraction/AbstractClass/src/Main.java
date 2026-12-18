//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GroceryItem milk = new ExpirableItem("Milk", 30, 20);

        GroceryItem rice = new PackagedItem("Rice", 60, 50);

        milk.displayItem();
        milk.validateStock();

        rice.displayItem();
        rice.validateStock();

    }
}