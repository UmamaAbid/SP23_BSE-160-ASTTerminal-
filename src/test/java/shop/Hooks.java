package shop;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Lifecycle hooks (Task 2D).
 */
public class Hooks {

    private final World world;

    public Hooks(World world) {   // same World instance injected by picocontainer
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();   // fresh cart before every scenario
        world.lastError = null;
        world.outcome = null;
    }

    @After
    public void tearDown() {
        world.cart = null;         // clean up
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("A step failed in scenario: " + scenario.getName());
        }
    }
}
