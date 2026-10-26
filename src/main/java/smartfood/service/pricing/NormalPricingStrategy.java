package smartfood.service.pricing;

import smartfood.domain.Order;

public class NormalPricingStrategy implements PricingStrategy {
    @Override
    public double calculateFinalPrice(Order order) {
        return order.getCalculatedTotal(); 
    }
}