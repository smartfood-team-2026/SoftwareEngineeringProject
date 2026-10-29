
package smartfood.service;

import org.junit.jupiter.api.Test;
import smartfood.domain.Restaurant;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RestaurantCatalogServiceMockitoTest {

    @Test
    void shouldReturnOpenRestaurantUsingMockito() {
        RestaurantCatalogService service =
                new RestaurantCatalogService();

        Restaurant openRestaurant = mock(Restaurant.class);
        Restaurant closedRestaurant = mock(Restaurant.class);

        when(openRestaurant.isOpen()).thenReturn(true);
        when(closedRestaurant.isOpen()).thenReturn(false);
        when(openRestaurant.getName()).thenReturn("Pizza House");

        service.addRestaurant(openRestaurant);
        service.addRestaurant(closedRestaurant);

        var result = service.getAvailableRestaurants();

        assertEquals(1, result.size());
        assertEquals("Pizza House", result.get(0).getName());

        verify(openRestaurant).isOpen();
        verify(closedRestaurant).isOpen();
    }
}
