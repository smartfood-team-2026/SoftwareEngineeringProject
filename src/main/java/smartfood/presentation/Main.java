
package smartfood.presentation;

import smartfood.domain.*;
import smartfood.service.*;

public class Main {

    public static void main(String[] args) {

        // 1. إعداد الخدمة وتسجيل المستخدمين
        AuthService authService = new AuthService();

        Customer customer = new Customer(
                "1", "ahmed", "123456", "Nablus"
        );

        authService.registerUser(customer);

        // تسجيل الدخول
        loginUser(authService, "ahmed", "123456");

        // 2. إعداد كتالوج المطاعم
        RestaurantCatalogService catalogService =
                new RestaurantCatalogService();

        Restaurant r1 = new Restaurant(
                "R1", "Pizza House", true
        );

        Restaurant r2 = new Restaurant(
                "R2", "Burger King", false
        );

        MenuItem item1 = new MenuItem(
                "M1", "Margherita Pizza", 25.0, true
        );

        MenuItem item2 = new MenuItem(
                "M2", "Pepperoni Pizza", 30.0, false
        );

        r1.addMenuItem(item1);
        r1.addMenuItem(item2);

        catalogService.addRestaurant(r1);
        catalogService.addRestaurant(r2);

        // طباعة المطاعم المفتوحة فقط
        System.out.println("\n--- Available Restaurants ---");

        for (Restaurant r : catalogService.getAvailableRestaurants()) {

            System.out.println("Restaurant: " + r.getName());

            // طباعة الأصناف المتاحة فقط
            System.out.println("Available Menu Items:");

            for (MenuItem item :
                    catalogService.getAvailableMenuItems(r)) {

                System.out.println(
                        " - " + item.getName()
                                + " | Price: $" + item.getPrice()
                );
            }
        }
    }

    // تسجيل الدخول ومعالجة حالة النجاح والفشل
    static void loginUser(
            AuthService authService,
            String username,
            String password) {

        try {
            User loggedUser = authService.login(username, password);

            System.out.println(
                    "Login Success! Welcome: "
                            + loggedUser.getUsername()
            );

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
    static void displayLoginResult(
            AuthService authService,
            String username,
            String password) {

        try {
            User loggedUser = authService.login(username, password);

            System.out.println(
                "Login Success! Welcome: " + loggedUser.getUsername()
            );

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
