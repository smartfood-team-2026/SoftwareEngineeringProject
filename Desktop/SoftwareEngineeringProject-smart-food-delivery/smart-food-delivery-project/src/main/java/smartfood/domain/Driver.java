package smartfood.domain;

public abstract class Driver {
    private String id;
    private String name;
    private boolean isAvailable;
    private double currentLatitude;
    private double currentLongitude;

    public Driver(String id, String name, double currentLatitude, double currentLongitude) {
        this.id = id;
        this.name = name;
        this.isAvailable = true; //نعتبر السائق غير مشغول 
        this.currentLatitude = currentLatitude;
        this.currentLongitude = currentLongitude;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    
    public double getCurrentLatitude() { return currentLatitude; }
    public double getCurrentLongitude() { return currentLongitude; }

    // نتأكد أنه السائق يستطيع توصيل المسافة المطلوبة
    public abstract boolean canHandleDistance(double distanceInKm);

	public String getVehicleType() {
		return null;
	}
}