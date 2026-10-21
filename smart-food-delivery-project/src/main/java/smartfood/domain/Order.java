package smartfood.domain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private String id;
    private Customer customer;
    private List<OrderItem> items;
    private String status;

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

    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }

        items.add(item);
    }

    public double getTotal() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public String getStatus() {
        return status;
    }
    

public void setStatus(String status) {
    if (status == null || status.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "Order status cannot be empty");
    }

    if ("Delivered".equals(this.status)) {
        throw new IllegalStateException(
                "Cannot modify a delivered order");
    }

    this.status = status;
}

  

public void cancelOrder() {
    if (!"Pending".equals(status)) {
        throw new IllegalStateException(
                "Only pending orders can be cancelled");
    }

    status = "Cancelled";
}

    
    
    
    
    
}




