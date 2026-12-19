package constructorcopymechanism;

import entities.Address;
import entities.Customer;

public class ShallowCopy {
    public void getShallowCopyAction()
        {
            Address address = new Address(500079,"Hyderabad","Telangana","Panama");
            Customer customer = new Customer("sohan",address);
            System.out.println("Customer1: "+customer);
            Customer customer2 = customer;
            System.out.println("Customer2: "+customer2);
            address.setPinCode(500078);

            System.out.println("After entities.Address PIN CODE update");
            System.out.println("Customer2: "+customer2);
            System.out.println("Customer1: "+customer);
        }
}
