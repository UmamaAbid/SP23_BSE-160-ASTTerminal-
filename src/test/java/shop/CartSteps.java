package shop;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions (Tasks 1C, 2B, 2C). Logic stays in Cart; these only drive it.
 */
public class CartSteps {

    private final World world;

    public CartSteps(World world) {   // shared World injected by picocontainer
        this.world = world;
    }

    // ---- Custom parameter type (Task 2C): parses "$12.50" into a double ----
    @ParameterType("\\$\\d+(?:\\.\\d{1,2})?")
    public double money(String value) {
        return Double.parseDouble(value.replace("$", ""));
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        assertTrue(world.cart.isEmpty());
    }

    @When("the customer adds {int} {string}")
    public void the_customer_adds(int quantity, String item) {
        world.cart.add(item, quantity);
    }

    @When("the customer tries to add {int} {string}")
    public void the_customer_tries_to_add(int quantity, String item) {
        try {
            world.cart.add(item, quantity);
        } catch (IllegalArgumentException e) {
            world.lastError = e;
        }
    }

    @When("the customer removes {string}")
    public void the_customer_removes(String item) {
        world.cart.remove(item);
    }

    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable table) {   // Task 2B
        for (Map<String, String> row : table.asMaps()) {
            world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    @When("the customer stocks {int} Backpacks, {int} Notebooks and {int} Pens")
    public void the_customer_stocks(int backpacks, int notebooks, int pens) {
        if (backpacks > 0) world.cart.add("Backpack", backpacks);
        if (notebooks > 0) world.cart.add("Notebook", notebooks);
        if (pens > 0) world.cart.add("Pen", pens);
    }

    @Then("the cart has {int} {string}")
    public void the_cart_has(int quantity, String item) {
        assertEquals(quantity, world.cart.quantityOf(item));
    }

    @Then("the cart does not contain {string}")
    public void the_cart_does_not_contain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the subtotal is \"{money}\"")
    public void the_subtotal_is(double expected) {        // uses {money}
        assertEquals(expected, world.cart.subtotal(), 0.001);
    }

    @Then("the shipping is \"{money}\"")
    public void the_shipping_is(double expected) {        // uses {money}
        assertEquals(expected, world.cart.shipping(world.cart.subtotal()), 0.001);
    }

    @Then("adding is refused with {string}")
    public void adding_is_refused_with(String message) {
        assertNotNull(world.lastError, "Expected an error but none was thrown");
        assertEquals(message, world.lastError.getMessage());
    }

    @Then("applying {string} gives {string}")
    public void applying_gives(String code, String expected) {
        String actual;
        try {
            double total = code.equals("NONE") ? world.cart.total() : world.cart.total(code);
            actual = String.format("$%.2f", total);
        } catch (IllegalArgumentException e) {
            actual = e.getMessage();
        }
        assertEquals(expected, actual);
    }
}
