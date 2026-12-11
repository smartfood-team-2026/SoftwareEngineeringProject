
package smartfood.service;

import smartfood.domain.MenuItem;
import smartfood.domain.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantCatalogService {

    private final List<Restaurant> restaurants = new ArrayList<>();

    // إضافة مطعم إلى القائمة
    public void addRestaurant(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null");
        }
        restaurants.add(restaurant);
    }

    // عرض المطاعم المفتوحة فقط
    public List<Restaurant> getAvailableRestaurants() {
        List<Restaurant> available = new ArrayList<>();

        for (Restaurant restaurant : restaurants) {
            if (restaurant.isOpen()) {
                available.add(restaurant);
            }
        }

        return available;
    }

    // عرض الأصناف المتاحة داخل مطعم معين
    public List<MenuItem> getAvailableMenuItems(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null");
        }

        List<MenuItem> availableItems = new ArrayList<>();

        for (MenuItem item : restaurant.getMenu()) {
            if (item.isAvailable()) {
                availableItems.add(item);
            }
        }

        return availableItems;
    }
}
