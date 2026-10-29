package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MotorcycleDriverTest {

    @Test
    void testCanHandleMediumDistance() {
        MotorcycleDriver driver = new MotorcycleDriver("D10", "Sami", 32.22, 35.25);
        assertTrue(driver.canHandleDistance(10.0));
        assertFalse(driver.canHandleDistance(20.0));
    }

    @Test
    void testVehicleType() {
        MotorcycleDriver driver = new MotorcycleDriver("D10", "Sami", 32.22, 35.25);
        assertEquals("Motorcycle", driver.getVehicleType());
    }
}