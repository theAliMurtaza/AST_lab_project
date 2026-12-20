package steps;

import io.cucumber.java.en.Then;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CartAssertionSteps {

    private final World world;

    public CartAssertionSteps(World world) {
        this.world = world;
    }

    @Then("the quantity of {string} should be {int}")
    public void quantity(String item, int expected) {

        assertEquals(
            expected,
            world.cart.getQuantity(item)
        );
    }

    @Then("the cart should contain {string}")
    public void contains(String item) {

        assertTrue(
            world.cart.containsItem(item),
            item + " should exist"
        );
    }

    @Then("the cart should not contain {string}")
    public void absent(String item) {

        assertFalse(
            world.cart.containsItem(item),
            item + " should be absent"
        );
    }

    @Then("the subtotal should be {double}")
    public void subtotal(double expected) {

        assertMoney(
            BigDecimal.valueOf(expected),
            world.cart.getSubtotal()
        );
    }

    @Then("the discounted subtotal should be {money}")
    public void discountSubtotal(BigDecimal expected) {

        assertMoney(
            expected,
            world.cart.getDiscountedSubtotal()
        );
    }

    @Then("the shipping charge should be {money}")
    public void shipping(BigDecimal expected) {

        assertMoney(expected, world.cart.getShipping());
    }

    @Then("the total should be {money}")
    public void total(BigDecimal expected) {

        assertMoney(expected, world.cart.getTotal());
    }

    @Then("the action should succeed")
    public void success() {

        assertNull(
            world.error,
            () -> "Unexpected error: " + world.error
        );
    }

    @Then("the action should give error {string}")
    public void error(String expected) {

        assertNotNull(
            world.error,
            "Expected an IllegalArgumentException"
        );

        assertEquals(expected, world.error.getMessage());
    }

    @Then("the action result should be {string}")
    public void result(String expected) {

        if ("SUCCESS".equals(expected)) {
            success();
        } else {
            error(expected);
        }
    }

    private static void assertMoney(
        BigDecimal expected,
        BigDecimal actual
    ) {

        assertEquals(
            0,
            expected.compareTo(actual),
            () -> "Expected $" + expected +
                  " but got $" + actual
        );
    }
}