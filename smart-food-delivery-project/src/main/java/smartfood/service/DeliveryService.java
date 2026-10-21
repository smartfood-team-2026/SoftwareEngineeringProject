
package smartfood.service;

public class DeliveryService {

    private static final double BASE_FEE = 5.0;
    private static final double FEE_PER_KM = 2.0;

    public double calculateDeliveryFee(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                    "Distance cannot be negative");
        }

        return BASE_FEE + (distanceKm * FEE_PER_KM);
    }
}
