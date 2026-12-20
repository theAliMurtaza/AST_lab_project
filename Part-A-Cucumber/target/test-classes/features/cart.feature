Feature: Shopping cart basics
  Customers can add and remove catalogue items and see accurate prices
  before checkout.

  @smoke @regression
  Scenario: Add one item
    Given an empty shopping cart
    When the customer adds 1 "Pen"
    Then the action should succeed
    And the quantity of "Pen" should be 1
    And the subtotal should be 2.0

  @regression
  Scenario: Adding the same item twice increases its quantity
    Given an empty shopping cart
    When the customer adds 1 "Pen"
    Then the action should succeed
    When the customer adds 2 "Pen"
    Then the action should succeed
    And the quantity of "Pen" should be 3
    And the subtotal should be 6.0

  @smoke @regression
  Scenario: Remove an item
    Given an empty shopping cart
    And the customer adds 2 "Notebook"
    When the customer removes "Notebook"
    Then the action should succeed
    And the quantity of "Notebook" should be 0
    And the subtotal should be 0.0

  @smoke @regression
  Scenario: An empty cart costs nothing
    Given an empty shopping cart
    Then the subtotal should be 0.0
    And the shipping charge should be $0.00
    And the total should be $0.00

  @regression
  Scenario: Calculate the subtotal of mixed items
    Given an empty shopping cart
    When the customer adds 2 "Pen"
    Then the action should succeed
    When the customer adds 3 "Notebook"
    Then the action should succeed
    And the cart should contain "Pen"
    And the cart should contain "Notebook"
    And the subtotal should be 19.0

  @regression
  Scenario: Charge shipping for a small order
    Given an empty shopping cart
    When the customer adds 1 "Backpack"
    Then the action should succeed
    And the shipping charge should be $5.00
    And the total should be $45.00

  @smoke @regression
  Scenario: Shipping is free for a qualifying order
    Given an empty shopping cart
    When the customer adds 1 "Headphones"
    Then the action should succeed
    And the shipping charge should be $0.00
    And the total should be $60.00

  @negative @regression
  Scenario: Refuse a quantity of zero
    Given an empty shopping cart
    When the customer adds 0 "Pen"
    Then the action should give error "Quantity must be at least 1"
    And the quantity of "Pen" should be 0

  @negative @regression
  Scenario: Refuse an eleventh unit
    Given an empty shopping cart
    And the customer adds 10 "Pen"
    When the customer adds 1 "Pen"
    Then the action should give error "Maximum quantity is 10"
    And the quantity of "Pen" should be 10

  @negative @regression
  Scenario: A removed item is no longer present
    Given an empty shopping cart
    And the customer adds 1 "Pen"
    And the customer adds 1 "Notebook"
    When the customer removes "Pen"
    Then the action should succeed
    And the cart should contain "Notebook"
    But the cart should not contain "Pen"
    And the subtotal should be 5.0