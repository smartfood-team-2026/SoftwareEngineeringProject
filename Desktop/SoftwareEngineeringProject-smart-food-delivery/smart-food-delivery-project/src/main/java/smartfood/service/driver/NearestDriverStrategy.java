package smartfood.service.driver;

import java.util.List;
import smartfood.domain.Driver;
import smartfood.domain.Order;

public class NearestDriverStrategy implements DriverSelectionStrategy {

    @Override
    public Driver selectDriver(List<Driver> availableDrivers, Order order, double deliveryDistanceKm) {
        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : availableDrivers) {
            if (driver.isAvailable() && driver.canHandleDistance(deliveryDistanceKm)) {
                // حساب مسافة افتراضية 
                double dist = Math.hypot(driver.getCurrentLatitude() - 0.0, driver.getCurrentLongitude() - 0.0);
                if (dist < minDistance) {
                    minDistance = dist;
                    nearestDriver = driver;
                }
            }
        }
        return nearestDriver;
    }

	@Override
	public Driver selectDriver(List<Driver> drivers, double orderLatitude, double orderLongitude) {

		return null;
	}

	@Override
	public Driver selectDriver(List<Driver> availableDrivers, Order order) {
		
		return null;
	}
}