package hybridInheritance;

public class HybridInheritance {

    public void getHybridInheritanceAction()
    {
        Driver d = new Driver();
        d.login();
        PremiumDriver premiumDriver = new PremiumDriver();

        Passenger passenger = new Passenger();
        passenger.login();
        passenger.bookRide();
        d.acceptRide();
        premiumDriver.trackLocation();
        premiumDriver.receivePayment();
        premiumDriver.viewPremiumBenefits();

    }
}
