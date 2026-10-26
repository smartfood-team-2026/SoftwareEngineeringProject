package smartfood.service.notification;

import smartfood.domain.Order;

public interface OrderObserver {
    void update(Order order, String message);
}