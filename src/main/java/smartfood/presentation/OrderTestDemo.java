package smartfood.presentation;
import smartfood.domain.Customer;
import smartfood.domain.MenuItem;
import smartfood.domain.Order;
import smartfood.domain.OrderItem;

public class OrderTestDemo {
    public static void main(String[] args) {
        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        MenuItem pizza =
                new MenuItem("M1", "Margherita Pizza", 25.0, true);

        Order order = new Order("O1", customer);

        order.addItem(new OrderItem(pizza, 2));

        System.out.println("Order ID: " + order.getId());
        System.out.println("Status: " + order.getStatus());
        System.out.println("Total: " + order.getTotal());
    }
}
