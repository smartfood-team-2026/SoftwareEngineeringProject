
package smartfood.service.driver;

import java.util.List;
import java.util.function.Predicate;

import smartfood.domain.Driver;
import smartfood.domain.Order;

/**
 * Strategy to select the fastest driver based on vehicle capabilities and availability.
 */
public class FastestDriverStrategy implements DriverSelectionStrategy {

    @Override
    public Driver selectDriver(List<Driver> availableDrivers, Order order) {
        return selectFastestDriver(availableDrivers, Driver::isAvailable);
    }

    @Override
    public Driver selectDriver(
            List<Driver> availableDrivers,
            Order order,
            double deliveryDistanceKm) {

        return selectFastestDriver(
                availableDrivers,
                driver -> driver.isAvailable()
                        && driver.canHandleDistance(deliveryDistanceKm)
        );
    }

    private Driver selectFastestDriver(
            List<Driver> availableDrivers,
            Predicate<Driver> eligibilityCondition) {

        if (availableDrivers == null || availableDrivers.isEmpty()) {
            return null;
        }

        Driver fastestDriver = null;
        int highestPriority = -1;

        for (Driver driver : availableDrivers) {
            if (eligibilityCondition.test(driver)) {
                int priority = getVehicleSpeedPriority(driver.getVehicleType());

                if (priority > highestPriority) {
                    highestPriority = priority;
                    fastestDriver = driver;
                }
            }
        }

        return fastestDriver;
    }

    private int getVehicleSpeedPriority(String vehicleType) {
        if (vehicleType == null) {
            return 0;
        }

        switch (vehicleType) {
            case "Car":
            case "Electric Vehicle":
                return 3;
            case "Motorcycle":
                return 2;
            case "Bicycle":
                return 1;
            default:
                return 0;
        }
    }

    @Override
    public Driver selectDriver(
            List<Driver> drivers,
            double orderLatitude,
            double orderLongitude) {
        return null;
    }
}
