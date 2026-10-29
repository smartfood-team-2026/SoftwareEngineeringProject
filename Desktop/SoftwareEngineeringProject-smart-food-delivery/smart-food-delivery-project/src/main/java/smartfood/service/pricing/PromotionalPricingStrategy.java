package smartfood.service.pricing;

import smartfood.domain.Order;

/**
 * Pricing strategy that applies a promotional discount percentage to the total order price.
 */
public class PromotionalPricingStrategy implements PricingStrategy {

    private double discountPercentage; // e.g., 0.20 for 20% discount

    public PromotionalPricingStrategy(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculatePrice(Order order) {
        if (order == null) {
            return 0.0;
        }
        double basePrice = order.calculateTotalPrice();
        double discountAmount = basePrice * discountPercentage;
        return Math.max(0.0, basePrice - discountAmount);
    }

	@Override
	public double calculateFinalPrice(Order order) {
		return 0;
	}
}