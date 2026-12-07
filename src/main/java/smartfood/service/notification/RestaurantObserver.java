package smartfood.service.notification;

import smartfood.domain.Order;

public class RestaurantObserver implements OrderObserver {
    @Override
    public void update(Order order, String message) {
        System.out.println("[Notification -> Restaurant]: Order #" + order.getOrderId() + " update: " + message);
    }
}