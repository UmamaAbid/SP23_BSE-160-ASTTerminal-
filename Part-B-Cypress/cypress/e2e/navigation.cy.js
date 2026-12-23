// Task 1 - Navigation tests. Each uses cy.visit() (via cy.login), cy.get()
// and cy.should().

describe("SauceDemo - Navigation", () => {

  beforeEach(() => {
    // Log in before each navigation test using the custom command.
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");
  });

  // Navigation Test 1: open the cart page and check the URL and heading.
  it("navigates to the cart page", () => {
    cy.get(".shopping_cart_link").click();

    cy.url().should("include", "/cart.html");
    cy.get(".title").should("have.text", "Your Cart");
  });

  // Navigation Test 2: visit two pages in sequence, checking each heading.
  it("visits the inventory then a product detail page", () => {
    cy.get(".title").should("have.text", "Products");          // page 1

    cy.get(".inventory_item_name").first().click();
    cy.url().should("include", "/inventory-item.html");         // page 2
    cy.get(".inventory_details_name").should("be.visible");
  });
});
