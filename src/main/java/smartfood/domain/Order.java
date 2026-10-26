package smartfood.domain;

import smartfood.service.notification.OrderObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * Represents a customer order in the Smart Food Delivery Management System.
 * Tracks order details, status lifecycle, total calculations, and notifies observers upon status updates.
 * 
 * @author Student Team
 * @version 1.0
 */
public class Order {
    
    /** Unique identifier for the order. */
    private String id;
    
    /** Customer who placed the order. */
    private Customer customer;
    
    /** List of items included in the order. */
    private List<OrderItem> items;
    
    /** Current status of the order lifecycle (e.g., Pending, Confirmed, Delivered). */
    private String status;
    
    /** Registered notification observers for status changes. */
    private List<OrderObserver> observers = new ArrayList<>();

    /**
     * Constructs a new Order instance with initial status set to Pending.
     * 
     * @param id The unique order ID. Must not be null or empty.
     * @param customer The customer placing the order. Must not be null.
     * @throws IllegalArgumentException if id is invalid or customer is null.
     */
    public Order(String id, Customer customer) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = "Pending";
    }

    /**
     * Adds an item to the order list.
     * 
     * @param item The OrderItem to add. Must not be null.
     * @throws IllegalArgumentException if item is null.
     */
    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }
        items.add(item);
    }

    /**
     * Calculates the gross subtotal of all items in the order.
     * 
     * @return The total cost of order items.
     */
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    /**
     * Gets the total calculated amount for pricing strategies.
     * 
     * @return The final calculated price.
     */
    public double getCalculatedTotal() {
        return getTotal();
    }

    /**
     * Gets the unique order ID.
     * 
     * @return The order ID string.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the order ID for observer notifications.
     * 
     * @return The order ID string.
     */
    public String getOrderId() {
        return id;
    }

    /**
     * Gets the customer associated with this order.
     * 
     * @return Customer object.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Gets an unmodifiable list of items in the order.
     * 
     * @return Immutable list of OrderItems.
     */
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Gets the current status of the order.
     * 
     * @return Order status string.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Updates the status of the order and notifies all registered observers.
     * Delivered orders cannot be modified.
     * 
     * @param newStatus The target order status.
     * @throws IllegalStateException if order is already Delivered.
     */
    public void setStatus(String newStatus) {
        if ("Delivered".equals(this.status)) {
            throw new IllegalStateException("Delivered orders cannot be modified");
        }
        this.status = newStatus;
        notifyObservers("Order status updated to: " + newStatus);
    }

    /**
     * Registers a new observer to receive status updates for this order.
     * 
     * @param observer The OrderObserver to register.
     */
    public void addObserver(OrderObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    /**
     * Removes an observer from status updates.
     * 
     * @param observer The OrderObserver to remove.
     */
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    /**
     * Triggers notifications to all registered observers with a custom message.
     * 
     * @param message The text message sent to observers.
     */
    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(this, message);
        }
    }
}