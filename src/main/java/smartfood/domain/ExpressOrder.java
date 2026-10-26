package smartfood.domain;

public class ExpressOrder extends Order {
    private double expressFee;

    public ExpressOrder(String id, Customer customer, double expressFee) {
        super(id, customer);
        this.expressFee = expressFee;
    }

    @Override
    public double getCalculatedTotal() {
        return super.getTotal() + expressFee; //  رسوم التوصيل السريع
    }

    public double getExpressFee() {
        return expressFee;
    }
}