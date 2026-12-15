public class LuxuryCabRide implements RideFare {
    @Override
    public double calculateFare(double km) {
        validateDistance(km);
        return 150 + (km * 25);
    }

    private void validateDistance(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
    }
}