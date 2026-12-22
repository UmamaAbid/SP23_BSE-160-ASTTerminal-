# Shopping Cart — Cucumber BDD

A small Java shopping cart (`shop.Cart`) specified with Gherkin and tested with
Cucumber 7 + JUnit 5 on the JUnit Platform.

## Requirements
- Java 17+ (tested on OpenJDK 25)
- Maven 3.9+

## Setup
```
git clone <your-repo-url>
cd shopping-cart-bdd
```

## Run all tests
```
mvn test
```
The first run downloads dependencies and may take a minute or two.

## Run by tag (Task 2E)
```
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@negative"
mvn test -Dcucumber.filter.tags="not @negative"   # exclude negatives
```

## Reports (Task 2F)
After `mvn test`, find:
- HTML: `target/cucumber-report.html`
- JSON: `target/cucumber-report.json`

## Project structure
```
src/main/java/shop/Cart.java                 business logic (SUT)
src/test/resources/features/cart.feature     Gherkin specifications
src/test/java/shop/CartSteps.java            step definitions + {money} type
src/test/java/shop/World.java                shared state (picocontainer)
src/test/java/shop/Hooks.java                @Before / @After / @AfterStep
src/test/java/RunCucumberTest.java           JUnit Platform Suite runner
src/test/resources/junit-platform.properties glue + reporting defaults
```

## Business rules
- Catalogue: Pen $2, Notebook $5, Backpack $40, Headphones $60. Max 10 of any one item.
- Quantity must be at least 1; adding an existing item increases its quantity.
- SAVE10 = 10% off any subtotal. SAVE20 = 20% off when subtotal >= $100. Other codes are invalid.
- Shipping $5, free when the discounted subtotal is $50 or more.
