package functional;

@FunctionalInterface
interface CreditEligibility {

    boolean isEligible(int creditScore);
}