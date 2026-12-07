package smartfood.presentation;

import smartfood.domain.Customer;
import smartfood.domain.MenuItem;
import smartfood.domain.Order;
import smartfood.domain.OrderItem;
import smartfood.domain.StandardOrder;
import smartfood.service.notification.EmailService;

public class OrderTestDemo {
    public static void main(String[] args) {
        Customer customer = new Customer("1", "ahmed", "123456", "Nablus");
        MenuItem pizza = new MenuItem("M1", "Margherita Pizza", 25.0, true);

        Order order = new StandardOrder("O1", customer);
        order.addItem(new OrderItem(pizza, 2));

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Status: " + order.getStatus());
        System.out.println("Total: " + order.calculateTotalPrice());

        // تجربة إرسال الإيميل
        try {
            EmailService emailService = new EmailService();
            emailService.sendEmail("s12323301@stu.najah.edu", 
                "Smart Food Delivery - Success Report", 
                "All tests passed and code coverage setup completed successfully!"
            );
        } catch (Exception e) {
            System.out.println("Email status: " + e.getMessage());
        }
    }
}