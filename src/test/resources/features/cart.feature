Feature: Shopping cart
  As a shopper
  I want a cart that prices items, applies discounts and charges shipping
  So that I always see the correct total

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item
    When the customer adds 1 "Pen"
    Then the cart has 1 "Pen"
    And the subtotal is "$2.00"

  @regression
  Scenario: Add the same item twice increases its quantity
    When the customer adds 1 "Notebook"
    And the customer adds 1 "Notebook"
    Then the cart has 2 "Notebook"
    And the subtotal is "$10.00"

  @regression
  Scenario: Remove an item
    When the customer adds 1 "Backpack"
    And the customer removes "Backpack"
    Then the cart does not contain "Backpack"

  @smoke
  Scenario: Empty cart total is zero
    Then the subtotal is "$0.00"

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    Then the subtotal is "$44.00"

  @regression
  Scenario: Shipping is charged below the free threshold
    When the customer adds 1 "Backpack"
    Then the shipping is "$5.00"

  @regression
  Scenario: Shipping is free at or above the threshold
    When the customer adds 1 "Headphones"
    Then the shipping is "$0.00"

  # ---- Negative scenarios (Task 1E) ----

  @negative
  Scenario: Quantity of zero is refused
    When the customer tries to add 0 "Pen"
    Then adding is refused with "Quantity must be at least 1"

  @negative
  Scenario: Adding an eleventh unit is refused
    Given the customer adds 10 "Pen"
    When the customer tries to add 1 "Pen"
    Then adding is refused with "Cannot have more than 10 of any one item"

  @negative
  Scenario: Removed item must not appear in the cart
    Given the customer adds 1 "Headphones"
    And the customer removes "Headphones"
    Then the cart does not contain "Headphones"

  # ---- Scenario Outline (Task 2A): discount codes + $50 shipping boundary ----

  @regression
  Scenario Outline: Totals for discount codes and shipping boundary
    When the customer stocks <backpacks> Backpacks, <notebooks> Notebooks and <pens> Pens
    Then applying "<code>" gives "<outcome>"

    Examples:
      | backpacks | notebooks | pens | code   | outcome      |
      | 1         | 0         | 0    | SAVE10 | $41.00       |
      | 2         | 3         | 2    | SAVE20 | $99.00       |
      | 2         | 4         | 0    | SAVE20 | $80.00       |
      | 1         | 0         | 0    | BOGUS  | Invalid code |
      | 1         | 2         | 0    | NONE   | $50.00       |
      | 1         | 0         | 0    | NONE   | $45.00       |

  # ---- Data Table (Task 2B) ----

  @regression
  Scenario: Adding items from a table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 3        |
      | Notebook | 2        |
    Then the subtotal is "$16.00"
