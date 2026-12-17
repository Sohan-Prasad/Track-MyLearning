package entities;

public class Customer {
    private String customerName;
    private Address address;

    public Customer(String customerName) {
        this.customerName = customerName;
    }

    public Customer(String customerName, Address address) {
        this.customerName = customerName;
        this.address = address;
    }
    public Customer(Customer customer)
    {
        this.customerName = customer.customerName;
        this.address = new Address(customer.getAddress());
    }
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "entities.Customer{" +
                "customerName='" + customerName + '\'' +
                ", address=" + address +
                '}';
    }
}
