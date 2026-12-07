package smartfood.domain;

public class CarDriver extends Driver {
    public CarDriver(String id, String name, double currentLatitude, double currentLongitude) {
        super(id, name, currentLatitude, currentLongitude);
    }

    @Override
    public boolean canHandleDistance(double distanceInKm) {
        return true; // السيارة تغطي كل المسافات
    }
    @Override
    public String getVehicleType() {
        return "Car";
    }
}