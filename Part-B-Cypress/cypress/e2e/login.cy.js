// Task 1 - Login tests. Each uses cy.visit(), cy.get() and cy.should().

describe("SauceDemo - Login", () => {

  // Login Test 1: valid username and password land on the inventory page.
  it("logs in with valid credentials", () => {
    cy.visit("/");
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  // Login Test 2: an incorrect password shows an error message.
  it("shows an error for an incorrect password", () => {
    cy.visit("/");
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrong_password");
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username and password do not match");
  });

  // Login Test 3: empty fields show a validation message.
  it("shows a validation message when both fields are empty", () => {
    cy.visit("/");
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username is required");
  });
});
