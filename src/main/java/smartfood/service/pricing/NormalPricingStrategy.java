package smartfood.service.pricing;

import smartfood.domain.Order;

public class NormalPricingStrategy implements PricingStrategy {
	@Override
	public double calculateFinalPrice(Order order) {
	    if (order == null) {
	        return 0.0;
	    }
	    return order.calculateTotalPrice();
	}

	@Override
	public double calculatePrice(Order order) {
	
		return 0;
	}
}