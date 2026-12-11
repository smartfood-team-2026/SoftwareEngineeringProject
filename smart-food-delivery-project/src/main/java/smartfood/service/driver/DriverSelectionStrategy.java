package smartfood.service.driver;

import java.util.List;
import smartfood.domain.Driver;
import smartfood.domain.Order;

public interface DriverSelectionStrategy {
    Driver selectDriver(List<Driver> availableDrivers, Order order, double deliveryDistanceKm);

	Driver selectDriver(List<Driver> drivers, double orderLatitude, double orderLongitude);

	Driver selectDriver(List<Driver> availableDrivers, Order order);
}