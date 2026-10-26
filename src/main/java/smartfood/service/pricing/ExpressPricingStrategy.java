package smartfood.service.pricing;

import smartfood.domain.Order;

public class ExpressPricingStrategy implements PricingStrategy {
    private final double extraFee;

    public ExpressPricingStrategy(double extraFee) {
        this.extraFee = extraFee;
    }

    @Override
    public double calculateFinalPrice(Order order) {
        return order.getCalculatedTotal() + extraFee;
    }
}