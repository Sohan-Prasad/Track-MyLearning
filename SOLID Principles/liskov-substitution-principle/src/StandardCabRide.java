public class StandardCabRide implements RideFare {
    @Override
    public double calculateFare(double km) {
        validateDistance(km);
        return 50 + (km * 12);
    }

    private void validateDistance(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
    }
}