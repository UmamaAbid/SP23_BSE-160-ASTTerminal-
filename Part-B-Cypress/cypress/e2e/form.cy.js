// Task 1 - Form test. Fills the checkout form and asserts the result.

describe("SauceDemo - Checkout form", () => {

  beforeEach(() => {
    cy.login("standard_user", "secret_sauce");
  });

  // Form Test 1: add an item, fill the checkout information form, submit it
  // and assert that the overview page is reached.
  it("completes the checkout information form", () => {
    cy.get("#add-to-cart-sauce-labs-backpack").click();
    cy.get(".shopping_cart_link").click();
    cy.get("#checkout").click();

    cy.get("#first-name").type("Umama");
    cy.get("#last-name").type("Khan");
    cy.get("#postal-code").type("54000");
    cy.get("#continue").click();

    cy.url().should("include", "/checkout-step-two.html");
    cy.get(".title").should("have.text", "Checkout: Overview");
  });
});
