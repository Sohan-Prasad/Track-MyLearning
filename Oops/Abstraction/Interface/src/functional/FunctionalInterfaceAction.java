package functional;

public class FunctionalInterfaceAction {
    public void functionalInterfaceAction()
    {
        System.out.println("Check Credit Card Eligibility");
        CreditEligibility eligibility = score -> score >= 700;
        System.out.println("Cibil Score is 750: "+(eligibility.isEligible(750)?" Eligible": "Not Eligible"));
        System.out.println("Cibil Score is 600: "+(eligibility.isEligible(600)?" Eligible": "Not Eligible"));
    }
}
