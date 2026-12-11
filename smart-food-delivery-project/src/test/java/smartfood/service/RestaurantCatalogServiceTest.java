
package smartfood.service;

import org.junit.jupiter.api.Test;
import smartfood.domain.MenuItem;
import smartfood.domain.Restaurant;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantCatalogServiceTest {

    @Test
    void shouldReturnOnlyOpenRestaurants() {
        RestaurantCatalogService service =
                new RestaurantCatalogService();

        Restaurant openRestaurant =
                new Restaurant("1", "Pizza House", true);

        Restaurant closedRestaurant =
                new Restaurant("2", "Burger House", false);

        service.addRestaurant(openRestaurant);
        service.addRestaurant(closedRestaurant);

        List<Restaurant> result =
                service.getAvailableRestaurants();

        assertEquals(1, result.size());
        assertEquals("Pizza House", result.get(0).getName());
    }

    @Test
    void shouldReturnOnlyAvailableMenuItems() {
        RestaurantCatalogService service =
                new RestaurantCatalogService();

        Restaurant restaurant =
                new Restaurant("1", "Pizza House", true);

        MenuItem availableItem =
                new MenuItem("1", "Margherita", 25.0, true);

        MenuItem unavailableItem =
                new MenuItem("2", "Pepperoni", 30.0, false);

        restaurant.addMenuItem(availableItem);
        restaurant.addMenuItem(unavailableItem);

        List<MenuItem> result =
                service.getAvailableMenuItems(restaurant);

        assertEquals(1, result.size());
        assertEquals("Margherita", result.get(0).getName());
    }

    @Test
    void shouldReturnEmptyListWhenNoRestaurantIsOpen() {
        RestaurantCatalogService service =
                new RestaurantCatalogService();

        Restaurant closedRestaurant =
                new Restaurant("1", "Burger House", false);

        service.addRestaurant(closedRestaurant);

        assertTrue(service.getAvailableRestaurants().isEmpty());
    }

@Test
void shouldRejectNullRestaurantWhenAdding() {
    RestaurantCatalogService service = new RestaurantCatalogService();

    assertThrows(IllegalArgumentException.class, () -> {
        service.addRestaurant(null);
    });
}

@Test
void shouldRejectNullRestaurantWhenGettingMenuItems() {
    RestaurantCatalogService service = new RestaurantCatalogService();

    assertThrows(IllegalArgumentException.class, () -> {
        service.getAvailableMenuItems(null);
    });
}

}
