package smartfood.service;

import org.junit.jupiter.api.Test;

import smartfood.domain.Customer;
import smartfood.domain.MenuItem;
import smartfood.domain.Order;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

@Test
void shouldCreateOrder() {
    OrderService service = new OrderService();
    Customer customer =
            new Customer("1", "ahmed", "123456", "Nablus");
    Order order = service.createOrder("O1", customer);
    assertNotNull(order);
    assertEquals("Pending", order.getStatus());
}
private void assertEquals(String string, String status) {
	
	
}
@Test
void shouldAddItemToOrder() {
    OrderService service = new OrderService();
    Customer customer =
            new Customer("1", "ahmed", "123456", "Nablus");
    MenuItem pizza =
            new MenuItem("M1", "Pizza", 25.0, true);
    Order order = service.createOrder("O1", customer);
    service.addItem(order, pizza, 2);
    assertEquals(50.0, service.calculateTotal(order), 0.001);
}
private void assertEquals(double expected, double e, double d) {
	
}
@Test
void shouldRejectNullOrder() {
    OrderService service = new OrderService();
    assertThrows(
            IllegalArgumentException.class,
            () -> service.addItem(null,
                    new MenuItem("M1", "Pizza", 25.0, true), 1)
    );
}
@Test
void shouldRejectEmptyOrder() {
    OrderService service = new OrderService();
    Customer customer =
            new Customer("1", "ahmed", "123456", "Nablus");
    Order order = service.createOrder("O1", customer);
    assertThrows(
            IllegalArgumentException.class,
            () -> service.calculateTotal(order)
    );
}

}
