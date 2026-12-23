// Task 2 - Assertions, aliases & custom commands.

describe("SauceDemo - Task 2: assertions, aliases & custom command", () => {

  // beforeEach Hook: visit the login page before every test in this spec,
  // so cy.visit() is not repeated inside each test.
  beforeEach(() => {
    cy.visit("/");
  });

  // Assertion Practice 1 - be.visible (targets the login button).
  it("asserts the login button is visible", () => {
    cy.get("#login-button").should("be.visible");
  });

  // Assertion Practice 2 - have.text (targets the logo).
  it("asserts the logo text", () => {
    cy.get(".login_logo").should("have.text", "Swag Labs");
  });

  // Assertion Practice 3 - have.attr (targets the username input).
  it("asserts the username field placeholder attribute", () => {
    cy.get("#user-name").should("have.attr", "placeholder", "Username");
  });

  // Negative Assertion - the error box does not exist before a failed login.
  it("asserts no error message exists initially", () => {
    cy.get('[data-test="error"]').should("not.exist");
  });

  // Alias Practice - save an element as an alias and reuse it later.
  it("uses an alias to fill and verify the username field", () => {
    cy.get("#user-name").as("usernameField");
    cy.get("@usernameField").type("standard_user");
    cy.get("@usernameField").should("have.value", "standard_user");
  });

  // Custom Command - reuse the login() command defined in commands.js.
  it("logs in using the custom command", () => {
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");
  });
});
