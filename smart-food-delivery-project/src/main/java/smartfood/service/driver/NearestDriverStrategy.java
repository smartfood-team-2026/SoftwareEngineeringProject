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
            	double dist = Math.hypot(
            		    driver.getCurrentLatitude(),
            		    driver.getCurrentLongitude()
            		);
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
        if (drivers == null || drivers.isEmpty()) {
            return null;
        }

        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                double distance = Math.hypot(
                    driver.getCurrentLatitude() - orderLatitude,
                    driver.getCurrentLongitude() - orderLongitude
                );

                if (distance < minDistance) {
                    minDistance = distance;
                    nearestDriver = driver;
                }
            }
        }

        return nearestDriver;
    }
    @Override
    public Driver selectDriver(List<Driver> availableDrivers, Order order) {
        if (availableDrivers == null || availableDrivers.isEmpty()) {
            return null;
        }

        for (Driver driver : availableDrivers) {
            if (driver.isAvailable()) {
                return driver;
            }
        }

        return null;
    }
	
}