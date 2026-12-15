//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IVegMenu vegMenu = new VegiterianCustomer();
        INonVegMenu nonVegMenu = new NonVegitarianCustomer();

        MenuMapper vegMenuMapper = new MenuMapper(vegMenu);
        MenuMapper nonVegMenuMapper = new MenuMapper(nonVegMenu);

    }
}