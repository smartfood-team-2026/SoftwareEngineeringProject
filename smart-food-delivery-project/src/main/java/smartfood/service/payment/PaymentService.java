package smartfood.service.payment;

import smartfood.domain.Order;

public interface PaymentService {
    boolean processPayment(Order order, double amount);
}