package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @Test
    void shouldCreateOrderItemAndCalculateSubtotal() {
        MenuItem pizza = new MenuItem("I1", "Pizza", 25.0, true);

        OrderItem orderItem = new OrderItem(pizza, 2);

        assertSame(pizza, orderItem.getMenuItem());
        assertEquals(2, orderItem.getQuantity());
        assertEquals(50.0, orderItem.getSubtotal());
    }

    @Test
    void shouldRejectNullMenuItem() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(null, 1)
        );

        assertEquals("Menu item cannot be null", exception.getMessage());
    }

    @Test
    void shouldRejectUnavailableMenuItem() {
        MenuItem pizza = new MenuItem("I1", "Pizza", 25.0, false);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, 1)
        );

        assertEquals("Menu item is not available", exception.getMessage());
    }

    @Test
    void shouldRejectZeroQuantity() {
        MenuItem pizza = new MenuItem("I1", "Pizza", 25.0, true);

        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, 0)
        );
    }

    @Test
    void shouldRejectNegativeQuantity() {
        MenuItem pizza = new MenuItem("I1", "Pizza", 25.0, true);

        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, -1)
        );
    }
}