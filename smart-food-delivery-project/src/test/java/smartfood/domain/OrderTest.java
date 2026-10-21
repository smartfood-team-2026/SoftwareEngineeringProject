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
    

    @Test
    void shouldUpdateOrderStatus() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);
        order.setStatus("Confirmed");

        assertEquals("Confirmed", order.getStatus());
    }

    @Test
    void shouldRejectEmptyOrderStatus() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);

        assertThrows(
                IllegalArgumentException.class,
                () -> order.setStatus("")
        );
    }

    
    @Test
    void shouldRejectNullOrderId() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        assertThrows(
                IllegalArgumentException.class,
                () -> new Order(null, customer)
        );
    }

    @Test
    void shouldRejectBlankOrderId() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        assertThrows(
                IllegalArgumentException.class,
                () -> new Order("   ", customer)
        );
    }

    @Test
    void shouldRejectNullCustomer() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Order("O1", null)
        );
    }

    @Test
    void shouldRejectNullOrderItem() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);

        assertThrows(
                IllegalArgumentException.class,
                () -> order.addItem(null)
        );
    }

    @Test
    void shouldRejectNullOrderStatus() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);

        assertThrows(
                IllegalArgumentException.class,
                () -> order.setStatus(null)
        );
    }

    @Test
    void shouldNotAllowDirectModificationOfOrderItems() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);

        assertThrows(
                UnsupportedOperationException.class,
                () -> order.getItems().add(
                        new OrderItem(
                                new MenuItem("M1", "Pizza", 25.0, true),
                                1
                        )
                )
        );
    }
    
    
    
    
    @Test
    void cancelPendingOrderShouldSetCancelledStatus() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);

        order.cancelOrder();

        assertEquals("Cancelled", order.getStatus());
    }

    @Test
    void shouldNotCancelOrderWhenStatusIsPreparing() {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        Order order = new Order("O1", customer);
        order.setStatus("Preparing");

        assertThrows(
                IllegalStateException.class,
                order::cancelOrder
        );
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}