public class FareEstimator {
    public double estimate(RideFare ride, double km) {
        return ride.calculateFare(km); // Works safely for any RideFare implementation
    }
}