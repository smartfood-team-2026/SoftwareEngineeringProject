package smartfood.service.pricing;

import smartfood.domain.Order;

public class ExpressPricingStrategy implements PricingStrategy {
    private final double extraFee;

    public ExpressPricingStrategy(double extraFee) {
        this.extraFee = extraFee;
    }

    @Override
    public double calculateFinalPrice(Order order) {
        if (order == null) {
            return 0.0;
        }
        return order.calculateTotalPrice() + extraFee;
    }

	@Override
	public double calculatePrice(Order order) {
		return 0;
	}
}