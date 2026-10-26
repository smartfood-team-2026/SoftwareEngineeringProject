package smartfood.presentation;

import smartfood.domain.*;
import smartfood.service.driver.*;
import smartfood.service.notification.*;
import smartfood.service.payment.*;
import smartfood.service.pricing.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Smart Food Delivery Management System ===");

        // 1. إنشاء الزبون والمطعم والعناصر
        Customer customer = new Customer("C101", "Ahmad", "pass123", "Amman, Jordan");
        MenuItem item1 = new MenuItem("M1", "Burger", 8.5, true);
        MenuItem item2 = new MenuItem("M2", "Fries", 3.0, true);

        // 2. إنشاء طلب عادي وتفعيل الإشعارات (Observer Pattern)
        Order order = new Order("ORD-001", customer);
        order.addItem(new OrderItem(item1, 2)); // 8.5 * 2 = 17.0
        order.addItem(new OrderItem(item2, 1)); // 3.0 * 1 = 3.0 -> المجموع 20.0

        // إضافة الملاحظين للاستماع للإشعارات
        order.addObserver(new CustomerObserver());
        order.addObserver(new RestaurantObserver());
        order.addObserver(new DriverObserver());

        System.out.println("\n--- Order Status Updates (Observer Pattern) ---");
        order.setStatus("Confirmed");
        order.setStatus("Preparing");

        // 3. اختبار استراتيجيات التسعير (Strategy Pattern)
        System.out.println("\n--- Pricing Strategies (Strategy Pattern) ---");
        PricingStrategy normalPricing = new NormalPricingStrategy();
        PricingStrategy peakPricing = new PeakHourPricingStrategy(1.2); // زيادة 20%
        PricingStrategy expressPricing = new ExpressPricingStrategy(5.0); // إضافة 5 دوانير

        System.out.println("Normal Price: $" + normalPricing.calculateFinalPrice(order));
        System.out.println("Peak Hour Price (1.2x): $" + peakPricing.calculateFinalPrice(order));
        System.out.println("Express Price (+$5): $" + expressPricing.calculateFinalPrice(order));

        // 4. اختبار اختيار السائق الذكي (Driver Selection Strategy)
        System.out.println("\n--- Driver Selection Strategy ---");
        List<Driver> drivers = new ArrayList<>();
        drivers.add(new BicycleDriver("D1", "Sami (Bicycle)", 31.95, 35.91));
        drivers.add(new CarDriver("D2", "Khaled (Car)", 31.97, 35.93));

        DriverSelectionStrategy selectionStrategy = new NearestDriverStrategy();
        Driver selectedDriver = selectionStrategy.selectDriver(drivers, order, 3.0);
        
        if (selectedDriver != null) {
            System.out.println("Selected Driver: " + selectedDriver.getName());
            selectedDriver.setAvailable(false); // تحويل الحالة إلى Busy
            order.setStatus("Out for Delivery");
        }

        // 5. معالجة الدفع النقدي (Cash Payment)
        System.out.println("\n--- Payment Processing ---");
        PaymentService cashPayment = new CashPaymentService();
        boolean paymentSuccess = cashPayment.processPayment(order, 20.0);
        
        if (paymentSuccess) {
            order.setStatus("Delivered");
        }

        // 6. اختبار أنواع الطلبات المتعددة 
        System.out.println("\n--- Polymorphism (Order Types) ---");
        ExpressOrder expressOrder = new ExpressOrder("ORD-002", customer, 4.0);
        expressOrder.addItem(new OrderItem(item1, 1));
        System.out.println("Express Order Total (with fee): $" + expressOrder.getCalculatedTotal());

        ScheduledOrder scheduledOrder = new ScheduledOrder("ORD-003", customer, "2026-10-30 18:00");
        System.out.println("Scheduled Order Delivery Time: " + scheduledOrder.getScheduledTime());

        System.out.println("\n=== System Demo Completed Successfully ===");
    }
}