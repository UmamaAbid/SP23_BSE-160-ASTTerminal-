// ---- Custom command (Task 2) -------------------------------------------
// Logs a user in on saucedemo so tests don't repeat these steps by hand.
Cypress.Commands.add("login", (username, password) => {
  cy.visit("/");
  cy.get("#user-name").clear().type(username);
  cy.get("#password").clear().type(password);
  cy.get("#login-button").click();
});
