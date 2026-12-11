package smartfood.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {

    @Test
    void shouldCreateRestaurantWithCorrectDetails() {
        Restaurant restaurant = new Restaurant("R1", "Pizza House", true);

        assertEquals("R1", restaurant.getId());
        assertEquals("Pizza House", restaurant.getName());
        assertTrue(restaurant.isOpen());
    }

    @Test
    void shouldUpdateRestaurantOpenStatus() {
        Restaurant restaurant = new Restaurant("R1", "Pizza House", true);

        restaurant.setOpen(false);

        assertFalse(restaurant.isOpen());
    }

    @Test
    void shouldInitializeWithEmptyMenu() {
        Restaurant restaurant = new Restaurant("R1", "Pizza House", true);

        assertNotNull(restaurant.getMenu());
        assertTrue(restaurant.getMenu().isEmpty());
    }

    @Test
    void shouldAddMenuItem() {
        Restaurant restaurant = new Restaurant("R1", "Pizza House", true);
        MenuItem pizza = new MenuItem("I1", "Pizza", 25.0, true);

        restaurant.addMenuItem(pizza);

        assertEquals(1, restaurant.getMenu().size());
        assertSame(pizza, restaurant.getMenu().get(0));
    }

    @Test
    void shouldAddMultipleMenuItems() {
        Restaurant restaurant = new Restaurant("R1", "Pizza House", true);
        MenuItem pizza = new MenuItem("I1", "Pizza", 25.0, true);
        MenuItem burger = new MenuItem("I2", "Burger", 20.0, true);

        restaurant.addMenuItem(pizza);
        restaurant.addMenuItem(burger);

        assertEquals(2, restaurant.getMenu().size());
        assertSame(pizza, restaurant.getMenu().get(0));
        assertSame(burger, restaurant.getMenu().get(1));
    }

@Test
void shouldRejectEmptyRestaurantId() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Restaurant("", "Pizza House", true);
    });
}

@Test
void shouldRejectEmptyRestaurantName() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Restaurant("R1", "", true);
    });
}

@Test
void shouldRejectNullMenuItem() {
    Restaurant restaurant = new Restaurant("R1", "Pizza House", true);

    assertThrows(IllegalArgumentException.class, () -> {
        restaurant.addMenuItem(null);
    });
}

@Test
void shouldPreventDirectMenuModification() {
    Restaurant restaurant = new Restaurant("R1", "Pizza House", true);

    assertThrows(UnsupportedOperationException.class, () -> {
        restaurant.getMenu().add(
            new MenuItem("I1", "Pizza", 25.0, true)
        );
    });
}

}