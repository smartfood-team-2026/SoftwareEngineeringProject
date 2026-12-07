package smartfood.domain;


public class MotorcycleDriver extends Driver {

    public MotorcycleDriver(String id, String name, double currentLatitude, double currentLongitude) {
        super(id, name, currentLatitude, currentLongitude);
    }

    @Override
    public boolean canHandleDistance(double distanceInKm) {
        // Motorcycle drivers handle medium distances (e.g., up to 15 km)
        return isAvailable() && distanceInKm > 0 && distanceInKm <= 15.0;
    }

    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
}