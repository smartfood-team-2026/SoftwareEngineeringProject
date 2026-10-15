package smartfood.service;

import smartfood.domain.MenuItem;
import smartfood.domain.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantCatalogService {
    private List<Restaurant> restaurants = new ArrayList<>();

    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    //  عرض المطاعم المتاحة (المفتوحة) فقط
    public List<Restaurant> getAvailableRestaurants() {
        List<Restaurant> available = new ArrayList<>();
        for (Restaurant r : restaurants) {
            if (r.isOpen()) {
                available.add(r);
            }
        }
        return available;
    }

    // عرض الأصناف المتاحة فقط داخل قائمة مطعم معين
    public List<MenuItem> getAvailableMenuItems(Restaurant restaurant) {
        List<MenuItem> availableItems = new ArrayList<>();
        for (MenuItem item : restaurant.getMenu()) {
            if (item.isAvailable()) {
                availableItems.add(item);
            }
        }
        return availableItems;
    }
}