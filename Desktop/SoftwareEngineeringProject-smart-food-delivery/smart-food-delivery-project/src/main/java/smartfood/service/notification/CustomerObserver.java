package smartfood.service.notification;

import smartfood.domain.Order;

public class CustomerObserver implements OrderObserver {
    @Override
    public void update(Order order, String message) {
        System.out.println("[Notification -> Customer]: Order #" + order.getOrderId() + " status update: " + message);
    }
}