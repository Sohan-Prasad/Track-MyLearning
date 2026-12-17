package hybridInheritance;

class PremiumDriver extends Driver
        implements GPSService, PaymentService {

    public void trackLocation() {
        System.out.println("Tracking driver location");
    }

    public void receivePayment() {
        System.out.println("Receiving ride payment");
    }

    void viewPremiumBenefits() {
        System.out.println("Viewing premium benefits");
    }
}