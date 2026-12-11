package smartfood.domain;

public class ExpressOrder extends Order {

    private double expressFee;

    public ExpressOrder(String orderId, Customer customer, double expressFee) {
        super(orderId, customer);
        this.expressFee = expressFee;
    }

    public double getExpressFee() {
        return expressFee;
    }

    @Override
    public String getOrderType() {
        return "Express";
    }

    @Override
    public double calculateTotalPrice() {
        return super.calculateTotalPrice() + expressFee;
    }
}