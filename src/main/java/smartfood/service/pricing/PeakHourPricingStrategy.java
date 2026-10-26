package smartfood.service.pricing;

import smartfood.domain.Order;

public class PeakHourPricingStrategy implements PricingStrategy {
    private final double surgeMultiplier;

    public PeakHourPricingStrategy(double surgeMultiplier) {
        this.surgeMultiplier = surgeMultiplier;
    }

    @Override
    public double calculateFinalPrice(Order order) {
        return order.getCalculatedTotal() * surgeMultiplier;
    }
}