package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.reset();
    }

    @AfterStep
    public void onStep(Scenario scenario) {

        if (scenario.isFailed()) {

            String message =
                "Failed step in: " + scenario.getName();

            if (world.error != null) {

                message += " | Captured error: "
                        + world.error.getMessage();
            }

            scenario.attach(
                message,
                "text/plain",
                "Failure details"
            );
        }
    }

    @After
    public void tearDown() {

        world.cart = null;
        world.error = null;
    }
}