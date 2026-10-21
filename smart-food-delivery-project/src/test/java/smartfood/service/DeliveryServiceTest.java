
package smartfood.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryServiceTest {

    @Test
    void shouldCalculateDeliveryFee() {
        DeliveryService service = new DeliveryService();

        assertEquals(11.0, service.calculateDeliveryFee(3));
    }

    @Test
    void shouldCalculateBaseFeeForZeroDistance() {
        DeliveryService service = new DeliveryService();

        assertEquals(5.0, service.calculateDeliveryFee(0));
    }

    @Test
    void shouldRejectNegativeDistance() {
        DeliveryService service = new DeliveryService();

        assertThrows(IllegalArgumentException.class,
                () -> service.calculateDeliveryFee(-1));
    }
}
