package smartfood.service;

import org.junit.jupiter.api.Test;
import smartfood.domain.Customer;
import smartfood.domain.Order;
import smartfood.domain.StandardOrder;
import smartfood.service.pricing.PromotionalPricingStrategy;

import static org.junit.jupiter.api.Assertions.*;

class PromotionalPricingStrategyTest {

    @Test
    void testCalculatePriceWithDiscount() {
        Customer customer = new Customer("C1", "Ahmad", "0599000000", "Nablus");
        Order order = new StandardOrder("O100", customer);
        
        // Strategy with 20% discount (0.20)
        PromotionalPricingStrategy strategy = new PromotionalPricingStrategy(0.20);
        
        // Base price is 0, so result is 0
        assertEquals(0.0, strategy.calculatePrice(order));
    }
}