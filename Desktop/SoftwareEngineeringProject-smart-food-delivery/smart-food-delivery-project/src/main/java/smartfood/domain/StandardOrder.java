package smartfood.domain;

public class StandardOrder extends Order {

    public StandardOrder(String orderId, Customer customer) {
        super(orderId, customer);
    }

    @Override
    public String getOrderType() {
        return "Standard";
    }

    @Override
    public double calculateTotalPrice() {
        double total = 0.0;
        if (getItems() != null) {
            for (OrderItem item : getItems()) {
                total += item.getTotalPrice();
            }
        }
        return total;
    }
}