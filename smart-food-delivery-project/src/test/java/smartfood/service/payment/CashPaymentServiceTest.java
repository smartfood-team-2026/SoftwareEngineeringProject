
package smartfood.service.payment;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import smartfood.domain.Customer;
import smartfood.domain.MenuItem;
import smartfood.domain.Order;
import smartfood.domain.OrderItem;
import smartfood.domain.StandardOrder;

class CashPaymentServiceTest {

    @Test
    void shouldAcceptSufficientPayment() {
        Customer customer = new Customer("1", "Ahmed", "123456", "Nablus");
        Order order = new StandardOrder("O1", customer);

        MenuItem item = new MenuItem("M1", "Pizza", 25.0, true);
        order.addItem(new OrderItem(item, 1));

        CashPaymentService service = new CashPaymentService();

        assertTrue(service.processPayment(order, 25.0));
    }

    @Test
    void shouldRejectInsufficientPayment() {
        Customer customer = new Customer("1", "Ahmed", "123456", "Nablus");
        Order order = new StandardOrder("O1", customer);

        MenuItem item = new MenuItem("M1", "Pizza", 25.0, true);
        order.addItem(new OrderItem(item, 1));

        CashPaymentService service = new CashPaymentService();

        assertFalse(service.processPayment(order, 20.0));
    }
}
