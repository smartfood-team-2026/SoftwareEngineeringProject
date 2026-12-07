package smartfood.service.driver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import smartfood.domain.Driver;
import smartfood.domain.Order;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FastestDriverStrategyTest {

    private FastestDriverStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new FastestDriverStrategy();
    }

    private Driver createTestDriver(String id, String vehicleType, boolean available, double maxDistance) {
        Driver driver = new Driver(id, "Driver " + id, 32.0, 35.0) {
            @Override
            public boolean canHandleDistance(double distanceInKm) {
                return distanceInKm <= maxDistance;
            }

            @Override
            public String getVehicleType() {
                return vehicleType;
            }
        };
        driver.setAvailable(available);
        return driver;
    }


    @Test
    void shouldReturnNullWhenDriversListIsNullOrEmpty() {
        assertNull(strategy.selectDriver(null, (Order) null));
        assertNull(strategy.selectDriver(Collections.emptyList(), (Order) null));
    }

    @Test
    void shouldIgnoreUnavailableDrivers() {
        Driver unavailableCar = createTestDriver("D1", "Car", false, 50.0);
        Driver availableBike = createTestDriver("D2", "Bicycle", true, 5.0);

        Driver selected = strategy.selectDriver(Arrays.asList(unavailableCar, availableBike), null);
        assertEquals("D2", selected.getId());
    }

    @Test
    void shouldSelectFastestVehicleAccordingToPriority() {
        Driver unknown = createTestDriver("D1", "Scooter", true, 10.0);
        Driver nullType = createTestDriver("D2", null, true, 10.0);
        Driver bike = createTestDriver("D3", "Bicycle", true, 10.0);
        Driver moto = createTestDriver("D4", "Motorcycle", true, 20.0);
        Driver car = createTestDriver("D5", "Car", true, 50.0);
        Driver ev = createTestDriver("D6", "Electric Vehicle", true, 50.0);

        List<Driver> drivers = Arrays.asList(unknown, nullType, bike, moto, car, ev);
        Driver selected = strategy.selectDriver(drivers, null);

        assertEquals("D5", selected.getId());
    }

    @Test
    void shouldKeepFirstDriverWhenNextDriverHasLowerOrEqualPriority() {
        Driver ev = createTestDriver("D1", "Electric Vehicle", true, 50.0);
        Driver moto = createTestDriver("D2", "Motorcycle", true, 20.0);

        Driver selected = strategy.selectDriver(Arrays.asList(ev, moto), null);
        assertEquals("D1", selected.getId());
    }


    @Test
    void shouldReturnNullWithDistanceWhenDriversListIsNullOrEmpty() {
        assertNull(strategy.selectDriver(null, null, 5.0));
        assertNull(strategy.selectDriver(Collections.emptyList(), null, 5.0));
    }

    @Test
    void shouldSelectFastestAvailableDriverWhoCanHandleDistance() {
        Driver unavailableCar = createTestDriver("D1", "Car", false, 50.0);
        Driver shortRangeBike = createTestDriver("D2", "Bicycle", true, 5.0);
        Driver validMoto = createTestDriver("D3", "Motorcycle", true, 20.0);
        Driver validEv = createTestDriver("D4", "Electric Vehicle", true, 30.0);
        Driver validBike = createTestDriver("D5", "Bicycle", true, 20.0);

        List<Driver> drivers = Arrays.asList(unavailableCar, shortRangeBike, validMoto, validEv, validBike);
        Driver selected = strategy.selectDriver(drivers, null, 15.0);

        assertEquals("D4", selected.getId());
    }


    @Test
    void shouldReturnNullForCoordinatesOverload() {
        Driver car = createTestDriver("D1", "Car", true, 50.0);
        assertNull(strategy.selectDriver(Collections.singletonList(car), 32.0, 35.0));
    }
}