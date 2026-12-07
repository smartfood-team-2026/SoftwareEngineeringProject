package smartfood.service.driver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import smartfood.domain.Driver;
import smartfood.domain.Order;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NearestDriverStrategyTest {

    private NearestDriverStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new NearestDriverStrategy();
    }

    private Driver createTestDriver(String id, double lat, double lon, boolean available, double maxDistance) {
        Driver driver = new Driver(id, "Driver " + id, lat, lon) {
            @Override
            public boolean canHandleDistance(double distanceInKm) {
                return distanceInKm <= maxDistance;
            }

            @Override
            public String getVehicleType() {
                return "Car";
            }
        };
        driver.setAvailable(available);
        return driver;
    }


    @Test
    void shouldReturnNullWithDistanceWhenListIsEmpty() {
        assertNull(strategy.selectDriver(Collections.emptyList(), null, 5.0));
    }

    @Test
    void shouldSelectNearestAvailableDriverWhoCanHandleDistance() {
        Driver unavailableNear = createTestDriver("D1", 1.0, 1.0, false, 50.0);
        Driver shortRangeNear = createTestDriver("D2", 1.0, 1.0, true, 5.0);
        Driver validFar = createTestDriver("D3", 10.0, 10.0, true, 20.0);
        Driver validCloser = createTestDriver("D4", 3.0, 4.0, true, 20.0);
        Driver validEvenFarther = createTestDriver("D5", 20.0, 20.0, true, 20.0);

        List<Driver> drivers = Arrays.asList(unavailableNear, shortRangeNear, validFar, validCloser, validEvenFarther);
        Driver selected = strategy.selectDriver(drivers, null, 15.0);

        assertEquals("D4", selected.getId());
    }


    @Test
    void shouldReturnNullForCoordinatesWhenListIsNullOrEmpty() {
        assertNull(strategy.selectDriver(null, 32.0, 35.0));
        assertNull(strategy.selectDriver(Collections.emptyList(), 32.0, 35.0));
    }

    @Test
    void shouldSelectNearestAvailableDriverToOrderCoordinates() {
        // إحداثيات الطلب: (30.0, 30.0)
        Driver unavailable = createTestDriver("D1", 30.0, 30.0, false, 50.0);
        Driver farDriver = createTestDriver("D2", 40.0, 40.0, true, 50.0);
        Driver nearDriver = createTestDriver("D3", 31.0, 31.0, true, 50.0);
        Driver fartherDriver = createTestDriver("D4", 50.0, 50.0, true, 50.0);

        List<Driver> drivers = Arrays.asList(unavailable, farDriver, nearDriver, fartherDriver);
        Driver selected = strategy.selectDriver(drivers, 30.0, 30.0);

        assertEquals("D3", selected.getId());
    }


    @Test
    void shouldReturnNullWithOrderWhenListIsNullOrEmpty() {
        assertNull(strategy.selectDriver(null, (Order) null));
        assertNull(strategy.selectDriver(Collections.emptyList(), (Order) null));
    }

    @Test
    void shouldReturnFirstAvailableDriverWithOrder() {
        Driver unavailable = createTestDriver("D1", 30.0, 30.0, false, 50.0);
        Driver firstAvailable = createTestDriver("D2", 35.0, 35.0, true, 50.0);
        Driver secondAvailable = createTestDriver("D3", 31.0, 31.0, true, 50.0);

        Driver selected = strategy.selectDriver(Arrays.asList(unavailable, firstAvailable, secondAvailable), null);
        assertEquals("D2", selected.getId());
    }

    @Test
    void shouldReturnNullWhenAllDriversAreUnavailable() {
        Driver d1 = createTestDriver("D1", 30.0, 30.0, false, 50.0);
        Driver d2 = createTestDriver("D2", 31.0, 31.0, false, 50.0);

        assertNull(strategy.selectDriver(Arrays.asList(d1, d2), null));
    }
}