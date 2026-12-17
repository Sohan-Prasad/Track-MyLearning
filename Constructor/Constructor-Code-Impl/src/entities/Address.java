package entities;

public class Address {
    private long pinCode;
    private String city;
    private String state;
    private String street;

    public Address(long pinCode, String city, String state, String street) {
        this.pinCode = pinCode;
        this.city = city;
        this.state = state;
        this.street = street;
    }
    public Address(Address address)
    {
        this.pinCode = address.getPinCode();
        this.city = address.getCity();
        this.state = address.getState();
        this.street = address.getStreet();
    }

    public long getPinCode() {
        return pinCode;
    }

    public void setPinCode(long pinCode) {
        this.pinCode = pinCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    @Override
    public String toString() {
        return "entities.Address{" +
                "pinCode=" + pinCode +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", street='" + street + '\'' +
                '}';
    }
}
