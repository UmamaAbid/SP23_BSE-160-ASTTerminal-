# Cypress E2E Tests — SauceDemo (CSE482 Part B)

End-to-end UI tests for https://www.saucedemo.com written with Cypress.

## Requirements
- Node.js 18+ (tested on Node 24)

## Setup
```
git clone <your-repo-url>
cd cypress-saucedemo
npm install
```
`npm install` downloads Cypress (first run also downloads the Cypress binary).

## Run the tests

Headless (terminal, good for screenshots of passing runs):
```
npx cypress run
```

Interactive (opens the Cypress app and a real browser):
```
npx cypress open
```
In the app choose **E2E Testing**, pick a browser, then click a spec.

## Task 1 — UI Test Suite
`cypress/e2e/login.cy.js`
- Login with valid credentials -> lands on the inventory page
- Login with a wrong password -> error message appears
- Login with empty fields -> validation message appears

`cypress/e2e/navigation.cy.js`
- Open the cart page -> URL and heading match
- Visit inventory then a product detail page -> each heading matches

`cypress/e2e/form.cy.js`
- Fill the checkout information form and reach the overview page

## Task 2 — Assertions, Aliases & Custom Commands
`cypress/e2e/task2.cy.js`
- Three assertion types: `be.visible`, `have.text`, `have.attr`
- Negative assertion: `not.exist`
- Alias practice: `.as('usernameField')` then `cy.get('@usernameField')`
- Custom command: `cy.login(user, pass)` (defined in `cypress/support/commands.js`)
- `beforeEach` hook runs `cy.visit('/')` before every test in the spec

## Test credentials (public demo site)
- Username: `standard_user`
- Password: `secret_sauce`

## Project structure
```
cypress.config.js            baseUrl + spec pattern
cypress/e2e/login.cy.js       login tests
cypress/e2e/navigation.cy.js  navigation tests
cypress/e2e/form.cy.js        checkout form test
cypress/e2e/task2.cy.js       assertions, alias, custom command, beforeEach
cypress/support/commands.js   custom cy.login() command
cypress/support/e2e.js        loads commands before every spec
```

## Task 2 reflection
One thing that was tricky was waiting for the right element after navigation:
the inventory page and the product detail page share similar markup, so a test
could assert too early. Using Cypress's built-in ret/retry on `cy.url()` and on
a heading selector (`.title` / `.inventory_details_name`) fixed it, because
Cypress waits for the assertion to pass instead of checking once. Writing the
`cy.login()` custom command also removed repeated login steps and made the
navigation and form specs much shorter and easier to read.
