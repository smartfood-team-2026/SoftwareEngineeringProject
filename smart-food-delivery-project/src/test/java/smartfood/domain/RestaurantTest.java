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
}