
package smartfood.service;

import org.junit.jupiter.api.Test;
import smartfood.domain.Customer;
import smartfood.domain.Order;
import smartfood.domain.StandardOrder;
import smartfood.domain.MenuItem;
import smartfood.domain.OrderItem;
import smartfood.service.pricing.PromotionalPricingStrategy;

import static org.junit.jupiter.api.Assertions.*;

class PromotionalPricingStrategyTest {

    @Test
    void testCalculatePriceWithDiscount() {
        Customer customer = new Customer("C1", "Ahmad", "0599000000", "Nablus");
        Order order = new StandardOrder("O100", customer);

        MenuItem item = new MenuItem("M1", "Burger", 100.0, true);
        order.addItem(new OrderItem(item, 1));

        PromotionalPricingStrategy strategy = new PromotionalPricingStrategy(0.20);

        assertEquals(80.0, strategy.calculatePrice(order), 0.001);
    }
}
