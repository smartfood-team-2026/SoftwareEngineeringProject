package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {

    @Test
    void shouldCreateMenuItemWithCorrectDetails() {
        MenuItem item = new MenuItem("I1", "Pizza", 25.0, true);

        assertEquals("I1", item.getId());
        assertEquals("Pizza", item.getName());
        assertEquals(25.0, item.getPrice());
        assertTrue(item.isAvailable());
    }

    @Test
    void shouldUpdateAvailabilityToFalse() {
        MenuItem item = new MenuItem("I1", "Pizza", 25.0, true);

        item.setAvailable(false);

        assertFalse(item.isAvailable());
    }

    @Test
    void shouldUpdateAvailabilityToTrue() {
        MenuItem item = new MenuItem("I1", "Pizza", 25.0, false);

        item.setAvailable(true);

        assertTrue(item.isAvailable());
    }

@Test
void shouldRejectEmptyId() {
    assertThrows(IllegalArgumentException.class, () -> {
        new MenuItem("", "Pizza", 25.0, true);
    });
}

@Test
void shouldRejectEmptyName() {
    assertThrows(IllegalArgumentException.class, () -> {
        new MenuItem("I1", "", 25.0, true);
    });
}

@Test
void shouldRejectNegativePrice() {
    assertThrows(IllegalArgumentException.class, () -> {
        new MenuItem("I1", "Pizza", -5.0, true);
    });
}

@Test
void shouldRejectInvalidPrice() {
    assertThrows(IllegalArgumentException.class, () -> {
        new MenuItem("I1", "Pizza", Double.NaN, true);
    });
}

}