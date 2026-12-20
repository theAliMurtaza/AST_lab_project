package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import java.util.Map;

public class CartActionSteps {

    private final World world;

    public CartActionSteps(World world) {
        this.world = world;
    }

    @Given("an empty shopping cart")
    public void emptyCart() {
        world.reset();
    }

    @When("the customer adds {int} {string}")
    public void addItem(int quantity, String item) {

        capture(() -> world.cart.addItem(item, quantity));
    }

    @When("the customer removes {string}")
    public void removeItem(String item) {

        capture(() -> world.cart.removeItem(item));
    }

    @When("the customer adds these items")
    public void addTable(DataTable table) {

        capture(() -> {

            for (Map<String, String> row : table.asMaps()) {

                world.cart.addItem(
                    row.get("item"),
                    Integer.parseInt(row.get("quantity"))
                );
            }
        });
    }

    @When("the customer applies discount code {string}")
    public void discount(String code) {

        capture(() -> {

            if (!"NONE".equals(code)) {
                world.cart.applyDiscount(code);
            }
        });
    }

    private void capture(Runnable action) {

        world.error = null;

        try {
            action.run();

        } catch (IllegalArgumentException error) {
            world.error = error;
        }
    }
}