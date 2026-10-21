package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void customerShouldBeCreatedWithCorrectDetails() {
        Customer customer = new Customer("C1", "rania", "123456", "Nablus");

        assertEquals("C1", customer.getId());
        assertEquals("rania", customer.getUsername());
        assertEquals("123456", customer.getPassword());
        assertEquals("CUSTOMER", customer.getRole());
        assertEquals("Nablus", customer.getAddress());
    }

    @Test
    void shouldUpdateCustomerAddress() {
        Customer customer = new Customer("C1", "rania", "123456", "Nablus");

        customer.setAddress("Ramallah");

        assertEquals("Ramallah", customer.getAddress());
    }
}