
package smartfood.presentation;

import org.junit.jupiter.api.Test;
import smartfood.service.AuthService;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void mainShouldDisplayLoginAndAvailableRestaurants() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));

            Main.main(new String[]{});

            String result = output.toString();

            assertTrue(result.contains("Login Success!"));
            assertTrue(result.contains("Pizza House"));
            assertTrue(result.contains("Margherita Pizza"));
            assertFalse(result.contains("Burger King"));
            assertFalse(result.contains("Pepperoni Pizza"));

        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void orderTestDemoShouldDisplayOrderDetails() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));

            OrderTestDemo.main(new String[]{});

            String result = output.toString();

            assertTrue(result.contains("Order ID: O1"));
            assertTrue(result.contains("Status: Pending"));
            assertTrue(result.contains("Total: 50.0"));

        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void loginShouldDisplayErrorForInvalidCredentials() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));

            AuthService authService = new AuthService();

            Main.displayLoginResult(
                authService, "wrong", "wrong"
            );

            String result = output.toString();

            assertTrue(result.contains("Error:"));
            assertTrue(result.contains("Invalid username or password"));

        } finally {
            System.setOut(originalOut);
        }
    }
}
