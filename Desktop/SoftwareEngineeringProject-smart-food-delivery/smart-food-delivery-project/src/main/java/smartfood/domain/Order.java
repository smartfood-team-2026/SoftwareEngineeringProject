package smartfood.domain;

import java.util.ArrayList;
import java.util.List;

import smartfood.service.notification.OrderObserver;

/**
 * Represents an abstract food delivery order in the Smart Food Delivery System.
 * Manages order items, customer details, assigned driver, and overall status.
 *
 * @author Smart Food Team
 * @version 1.0
 */
public abstract class Order {

    /** Unique identifier for the order. */
    private String orderId;

    /** Customer who placed the order. */
    private Customer customer;

    /** Driver assigned to deliver the order. */
    private Driver driver;

    /** List of menu items included in this order. */
    private List<OrderItem> items;

    /** Current status of the order (e.g., Pending, Dispatched, Delivered). */
    private String status;

    /** List of registered observers. */
    private List<OrderObserver> observers;

    /**
     * Constructs a new Order with specified ID and customer.
     *
     * @param orderId  The unique identifier of the order.
     * @param customer The customer placing the order.
     */
    public Order(String orderId, Customer customer) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        }
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.status = "Pending";
    }

    /**
     * Adds an item to the order list.
     *
     * @param item The order item to add.
     */
    public void addItem(OrderItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    /**
     * Calculates the total base price of all items in the order.
     *
     * @return Total price as a double.
     */
    public double calculateTotalPrice() {
        double total = 0.0;
        if (items != null) {
            for (OrderItem item : items) {
                total += item.getTotalPrice();
            }
        }
        return total;
    }

    /**
     * Compatibility getter for calculateTotalPrice.
     */
    public double getTotalPrice() {
        return calculateTotalPrice();
    }

    /**
     * Compatibility getter for total price as a double value.
     */
    public double getTotal() {
        return calculateTotalPrice();
    }

    /**
     * Compatibility method for total calculation.
     */
    public double getCalculatedTotal() {
        return calculateTotalPrice();
    }

    /**
     * Observer Pattern: Adds an observer to listen for order status updates.
     */
    public void addObserver(OrderObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Observer Pattern: Notifies all registered observers about updates.
     */
    public void notifyObservers(String message) {
        if (observers != null) {
            for (OrderObserver observer : observers) {
                observer.update(this, message);
            }
        }
    }

    /**
     * Gets the order type name.
     *
     * @return String representation of order type.
     */
    public abstract String getOrderType();

    // --- Getters & Setters ---

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public List<OrderItem> getItems() { return items; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        if ("Delivered".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("Cannot change status of a delivered order.");
        }
        this.status = status;
        notifyObservers("Status updated to: " + status);
    }
}