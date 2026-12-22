package shop;

/**
 * Shared state injected into step classes by cucumber-picocontainer (Task 2G).
 * Holds the cart under test and the last caught exception.
 */
public class World {
    public Cart cart;
    public Exception lastError;
    public String outcome;
}
