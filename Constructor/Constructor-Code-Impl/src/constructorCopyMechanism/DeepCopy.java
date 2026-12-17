package constructorCopyMechanism;

import entities.Address;
import entities.Customer;

public class DeepCopy {
    public void getDeepCopyAction()
    {
        Address address = new Address(500070,"Hyderabad","Telangana","Vanasthalipuram");

        Customer customer = new Customer("sohan",address);
        Customer customer1 = new Customer(customer);

        System.out.println(customer);
        address.setPinCode(508266);
        System.out.println("Adderess: "+address);
        System.out.println("entities.Customer after entities.Address Change: "+customer);
        System.out.println("Customer1 after entities.Address Change: "+customer1);
    }
}
