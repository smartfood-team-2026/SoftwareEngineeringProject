package smartfood.domain;


public class ElectricVehicleDriver extends Driver {

    private double batteryLevel; // Battery percentage (0.0 to 100.0)

    public ElectricVehicleDriver(String id, String name, double currentLatitude, double currentLongitude, double batteryLevel) {
        super(id, name, currentLatitude, currentLongitude);
        this.batteryLevel = batteryLevel;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    @Override
    public boolean canHandleDistance(double distanceInKm) {
        // EV drivers require at least 20% battery to take a delivery
        return isAvailable() && batteryLevel >= 20.0 && distanceInKm <= 30.0;
    }

    @Override
    public String getVehicleType() {
        return "Electric Vehicle";
    }
}