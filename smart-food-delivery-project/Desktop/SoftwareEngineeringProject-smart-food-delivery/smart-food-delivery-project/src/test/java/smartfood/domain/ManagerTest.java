package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ManagerTest {

    @Test
    void managerShouldBeCreatedWithCorrectDetails() {
        Manager manager = new Manager("M1", "rania", "123456");

        assertEquals("M1", manager.getId());
        assertEquals("rania", manager.getUsername());
        assertEquals("123456", manager.getPassword());
        assertEquals("MANAGER", manager.getRole());
    }
}