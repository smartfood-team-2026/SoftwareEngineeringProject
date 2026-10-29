package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ElectricVehicleDriverTest {

    @Test
    void testCanHandleDistanceWithSufficientBattery() {
        ElectricVehicleDriver driver = new ElectricVehicleDriver("D11", "Mohammed", 32.22, 35.25, 80.0);
        assertTrue(driver.canHandleDistance(15.0));
    }

    @Test
    void testRejectWhenBatteryIsLow() {
        ElectricVehicleDriver driver = new ElectricVehicleDriver("D12", "Laila", 32.22, 35.25, 15.0);
        assertFalse(driver.canHandleDistance(10.0)); // < 20% battery should fail
    }
}