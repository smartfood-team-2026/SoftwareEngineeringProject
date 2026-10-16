package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderShouldHavePendingStatus() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);

        assertEquals("Pending", order.getStatus());
    }

    @Test
    void totalShouldIncludeItemQuantities() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        MenuItem pizza =
                new MenuItem("M1", "Pizza", 25.0, true);

        Order order = new Order("O1", customer);
        order.addItem(new OrderItem(pizza, 2));

        assertEquals(50.0, order.getTotal(), 0.001);
    }

    @Test
    void unavailableItemShouldBeRejected() {
        MenuItem pizza =
                new MenuItem("M1", "Pizza", 25.0, false);

        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, 1)
        );
    }

    @Test
    void zeroQuantityShouldBeRejected() {
        MenuItem pizza =
                new MenuItem("M1", "Pizza", 25.0, true);

        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, 0)
        );
    }
}
