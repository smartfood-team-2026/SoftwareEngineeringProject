package smartfood.service.notification;

import smartfood.domain.Order;

public class DriverObserver implements OrderObserver {
    @Override
    public void update(Order order, String message) {
        System.out.println("[Notification -> Driver]: Order #" + order.getOrderId() + " update: " + message);
    }
}