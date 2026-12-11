package smartfood.domain;

import java.util.ArrayList;
import java.util.List;

import smartfood.service.notification.OrderObserver;

/**
 * Represents an abstract food delivery order in the Smart Food Delivery System.
 * Manages order items, customer details, assigned driver, observers, and overall status.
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

    /** Current status of the order (e.g., Pending, Confirmed, Preparing, Ready, Out for Delivery, Delivered). */
    private String status;

    /** List of registered observers listening for order status updates. */
    private List<OrderObserver> observers;

    /**
     * Constructs a new Order with the specified ID and customer.
     *
     * @param orderId  The unique identifier of the order.
     * @param customer The customer placing the order.
     * @throws IllegalArgumentException if {@code orderId} is null or empty.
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
     * Adds an item to the order list if it is not null.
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
     * Compatibility getter for {@link #calculateTotalPrice()}.
     *
     * @return Total price of the order.
     */
    public double getTotalPrice() {
        return calculateTotalPrice();
    }

    /**
     * Compatibility getter for total price as a double value.
     *
     * @return Total price of the order.
     */
    public double getTotal() {
        return calculateTotalPrice();
    }

    /**
     * Compatibility method for total calculation.
     *
     * @return Total calculated price of the order.
     */
    public double getCalculatedTotal() {
        return calculateTotalPrice();
    }

    /**
     * Observer Pattern: Registers an observer to receive order status updates.
     *
     * @param observer The observer to register.
     */
    public void addObserver(OrderObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Observer Pattern: Notifies all registered observers about order updates.
     *
     * @param message The notification message to broadcast.
     */
    public void notifyObservers(String message) {
        if (observers != null) {
            for (OrderObserver observer : observers) {
                observer.update(this, message);
            }
        }
    }

    /**
     * Gets the specific order type name.
     *
     * @return String representation of the order type.
     */
    public abstract String getOrderType();

    // --- Getters & Setters ---

    /**
     * Gets the unique identifier of this order.
     *
     * @return The order ID.
     */
    public String getOrderId() {
        return orderId;
    }

    /**
     * Gets the customer who placed this order.
     *
     * @return The {@link Customer} object.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Gets the driver currently assigned to this order.
     *
     * @return The assigned {@link Driver}, or {@code null} if none is assigned.
     */
    public Driver getDriver() {
        return driver;
    }

    /**
     * Assigns a delivery driver to this order.
     *
     * @param driver The {@link Driver} to assign.
     */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Gets the list of items included in this order.
     *
     * @return List of {@link OrderItem} objects.
     */
    public List<OrderItem> getItems() {
        return items;
    }

    /**
     * Gets the current status of the order.
     *
     * @return Current order status string.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Updates the status of the order and notifies all registered observers.
     *
     * @param status The new status to set.
     * @throws IllegalStateException if the order has already been delivered.
     */
    public void setStatus(String status) {
        if ("Delivered".equalsIgnoreCase(this.status)) {
            throw new IllegalStateException("Cannot change status of a delivered order.");
        }
        this.status = status;
        notifyObservers("Status updated to: " + status);
    }
}