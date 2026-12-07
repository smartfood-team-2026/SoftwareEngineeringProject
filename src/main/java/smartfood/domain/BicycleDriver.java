package smartfood.domain;

public class BicycleDriver extends Driver {
    private static final double MAX_DISTANCE_KM = 5.0; // قيود مسافة الدراجة

    public BicycleDriver(String id, String name, double currentLatitude, double currentLongitude) {
        super(id, name, currentLatitude, currentLongitude);
    }

    @Override
    public boolean canHandleDistance(double distanceInKm) {
        return distanceInKm <= MAX_DISTANCE_KM;
    }
    @Override
    public String getVehicleType() {
        return "Bicycle";
    }
}