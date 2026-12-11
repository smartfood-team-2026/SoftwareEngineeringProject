package smartfood.service.pricing;

import smartfood.domain.Order;

public interface PricingStrategy {
    double calculateFinalPrice(Order order);

	double calculatePrice(Order order);
}