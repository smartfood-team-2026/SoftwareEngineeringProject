package smartfood.service;

import smartfood.domain.Customer;
import smartfood.domain.MenuItem;
import smartfood.domain.Order;
import smartfood.domain.OrderItem;
import smartfood.domain.StandardOrder;

public class OrderService {

    // Create a new order for a customer
    public Order createOrder(String orderId, Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID cannot be empty");
        }
        return new StandardOrder(orderId, customer);
    }

    // Add an item to an order
    public void addItem(Order order, MenuItem menuItem, int quantity) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (menuItem == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }
        OrderItem item = new OrderItem(menuItem, quantity);
        order.addItem(item);
    }

    // Calculate the total price of an order
    public double calculateTotal(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order cannot be empty");
        }
        return order.getTotal();
    }

}
