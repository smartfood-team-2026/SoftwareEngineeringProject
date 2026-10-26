package smartfood.service.payment;

import smartfood.domain.Order;

public class CashPaymentService implements PaymentService {
    @Override
    public boolean processPayment(Order order, double amount) {
        if (order == null || amount < order.getCalculatedTotal()) {
            return false; // رفض المبلغ إذا كان ناقص
        }
        System.out.println("Cash payment of $" + amount + " processed successfully for Order #" + order.getId());
        return true;
    }
}