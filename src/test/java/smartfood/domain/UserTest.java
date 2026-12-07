package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private static class TestUser extends User {
        TestUser(String id, String username, String password, String role) {
            super(id, username, password, role);
        }
    }

    @Test
    void shouldCreateUserWithCorrectDetails() {
        User user = new TestUser("U1", "rania", "123456", "CUSTOMER");

        assertEquals("U1", user.getId());
        assertEquals("rania", user.getUsername());
        assertEquals("123456", user.getPassword());
        assertEquals("CUSTOMER", user.getRole());
    }
}