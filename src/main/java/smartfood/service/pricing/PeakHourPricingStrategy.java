package smartfood.service.pricing;

import smartfood.domain.Order;

public class PeakHourPricingStrategy implements PricingStrategy {
    private final double surgeMultiplier;

    public PeakHourPricingStrategy(double surgeMultiplier) {
        this.surgeMultiplier = surgeMultiplier;
    }

    @Override
    public double calculateFinalPrice(Order order) {
        if (order == null) {
            return 0.0;
        }
        return order.calculateTotalPrice() * surgeMultiplier;
    }
	@Override
	public double calculatePrice(Order order) {
		
		return 0;
	}
}