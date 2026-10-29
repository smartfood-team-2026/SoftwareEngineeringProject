package smartfood.domain;

import org.junit.jupiter.api.Test;
import smartfood.service.driver.*;
import smartfood.service.notification.*;
import smartfood.service.payment.*;
import smartfood.service.pricing.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderShouldHavePendingStatus() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        Order order = new StandardOrder("O1", customer);
        assertEquals("Pending", order.getStatus());
    }

    @Test
    void totalShouldIncludeItemQuantities() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem pizza = new MenuItem("M1", "Pizza", 25.0, true);
        Order order = new StandardOrder("O1", customer);
        order.addItem(new OrderItem(pizza, 2));

        assertEquals(50.0, order.calculateTotalPrice(), 0.001);
    }

    @Test
    void unavailableItemShouldBeRejected() {
        MenuItem pizza = new MenuItem("M1", "Pizza", 25.0, false);
        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, 1)
        );
    }

    @Test
    void zeroQuantityShouldBeRejected() {
        MenuItem pizza = new MenuItem("M1", "Pizza", 25.0, true);
        assertThrows(
                IllegalArgumentException.class,
                () -> new OrderItem(pizza, 0)
        );
    }

    @Test
    void deliveredOrderShouldThrowExceptionWhenStatusChanges() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        Order order = new StandardOrder("O1", customer);
        order.setStatus("Delivered");

        assertThrows(IllegalStateException.class, () -> order.setStatus("Cancelled"));
    }

    @Test
    void orderShouldNotifyObserversOnStatusUpdate() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        Order order = new StandardOrder("O1", customer);
        
        final boolean[] notified = {false};
        OrderObserver testObserver = (ord, msg) -> notified[0] = true;

        order.addObserver(testObserver);
        order.setStatus("Confirmed");

        assertTrue(notified[0]);
    }

    @Test
    void normalPricingStrategyShouldReturnExactTotal() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem item = new MenuItem("M1", "Burger", 10.0, true);
        Order order = new StandardOrder("O1", customer);
        order.addItem(new OrderItem(item, 2)); // 20.0

        PricingStrategy strategy = new NormalPricingStrategy();
        assertEquals(20.0, strategy.calculateFinalPrice(order), 0.001);
    }

    @Test
    void peakHourPricingStrategyShouldApplyMultiplier() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem item = new MenuItem("M1", "Burger", 10.0, true);
        Order order = new StandardOrder("O1", customer);
        order.addItem(new OrderItem(item, 2)); // 20.0

        PricingStrategy strategy = new PeakHourPricingStrategy(1.5); // زيادة 50%
        assertEquals(30.0, strategy.calculateFinalPrice(order), 0.001);
    }

    @Test
    void expressPricingStrategyShouldAddExpressFee() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem item = new MenuItem("M1", "Burger", 10.0, true);
        Order order = new StandardOrder("O1", customer);
        order.addItem(new OrderItem(item, 2)); // 20.0

        PricingStrategy strategy = new ExpressPricingStrategy(5.0); // رسم إضافي 5
        assertEquals(25.0, strategy.calculateFinalPrice(order), 0.001);
    }

    @Test
    void nearestDriverStrategyShouldSelectClosestAvailableDriver() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        Order order = new StandardOrder("O1", customer);

        List<Driver> drivers = new ArrayList<>();
        drivers.add(new BicycleDriver("D1", "Close Driver", 0.1, 0.1));
        drivers.add(new CarDriver("D2", "Far Driver", 10.0, 10.0));

        DriverSelectionStrategy strategy = new NearestDriverStrategy();
        Driver selected = strategy.selectDriver(drivers, order, 2.0);

        assertEquals("Close Driver", selected.getName());
    }

    @Test
    void bicycleDriverShouldRejectLongDistanceDelivery() {
        Driver bicycleDriver = new BicycleDriver("D1", "Sami", 0.0, 0.0);
        
        assertTrue(bicycleDriver.canHandleDistance(4.0));
        assertFalse(bicycleDriver.canHandleDistance(8.0)); // أكبر من 5km
    }

    @Test
    void cashPaymentShouldSucceedWithExactOrHigherAmount() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem item = new MenuItem("M1", "Burger", 10.0, true);
        Order order = new StandardOrder("O1", customer);
        order.addItem(new OrderItem(item, 1)); // 10.0

        PaymentService paymentService = new CashPaymentService();
        assertTrue(paymentService.processPayment(order, 10.0));
        assertFalse(paymentService.processPayment(order, 5.0)); // السعر أقل من المطلوب
    }

    @Test
    void expressOrderShouldIncludeExtraFeeInCalculatedTotal() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem item = new MenuItem("M1", "Burger", 10.0, true);
        
        ExpressOrder expressOrder = new ExpressOrder("EO1", customer, 3.0);
        expressOrder.addItem(new OrderItem(item, 2)); // 20 + 3 = 23

        assertEquals(23.0, expressOrder.calculateTotalPrice(), 0.001);
    }

    @Test
    void scheduledOrderShouldThrowExceptionIfTimeIsEmpty() {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");

        assertThrows(
                IllegalArgumentException.class,
                () -> new ScheduledOrder("SO1", customer, "  ")
        );
    }
}