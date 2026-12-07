
package smartfood.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import smartfood.domain.Customer;
import smartfood.domain.User;

class AuthServiceTest {

    @Test
    void shouldLoginWithCorrectCredentials() {
        AuthService authService = new AuthService();

        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        authService.registerUser(customer);

        User loggedInUser =
                authService.login("ahmed", "123456");

        assertEquals("ahmed", loggedInUser.getUsername());
        assertEquals("CUSTOMER", loggedInUser.getRole());
    }

    @Test
    void shouldRejectWrongPassword() {
        AuthService authService = new AuthService();

        Customer customer =
                new Customer("1", "ahmed", "123456", "Nablus");

        authService.registerUser(customer);

        assertThrows(IllegalArgumentException.class, () -> {
            authService.login("ahmed", "wrongPassword");
        });
    }

    @Test
    void shouldRejectUnknownUsername() {
        AuthService authService = new AuthService();

        assertThrows(IllegalArgumentException.class, () -> {
            authService.login("unknown", "123456");
        });
    }
    @Test
    void shouldRejectEmptyUsername() {
        AuthService authService = new AuthService();

        assertThrows(IllegalArgumentException.class, () -> {
            authService.login("", "123456");
        });
    }

    @Test
    void shouldRejectEmptyPassword() {
        AuthService authService = new AuthService();

        assertThrows(IllegalArgumentException.class, () -> {
            authService.login("ahmed", "");
        });
    }
}
