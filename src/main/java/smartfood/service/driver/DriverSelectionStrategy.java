package smartfood.service.driver;

import java.util.List;
import smartfood.domain.Driver;
import smartfood.domain.Order;

public interface DriverSelectionStrategy {
    Driver selectDriver(List<Driver> availableDrivers, Order order, double deliveryDistanceKm);
}