Feature: Discounts and shipping
  Customers receive eligible discounts before shipping is calculated.

  Background:
    Given an empty shopping cart

  @regression
  Scenario Outline: Apply a discount and calculate shipping

    Given the customer adds these items

      | item    | quantity |
      | <item1> | <qty1>   |
      | <item2> | <qty2>   |
      | <item3> | <qty3>   |

    And the action should succeed
    And the subtotal should be <subtotal>

    When the customer applies discount code "<code>"

    Then the action result should be "<result>"
    And the discounted subtotal should be <discounted>
    And the shipping charge should be <shipping>

    Examples: Discounts and boundary values

      | item1      | qty1 | item2    | qty2 | item3    | qty3 | subtotal | code   | result  | discounted | shipping |
      | Backpack   | 1    | Notebook | 1    | Notebook | 1    | 50.0     | SAVE10 | SUCCESS | $45.00     | $5.00    |
      | Headphones | 1    | Notebook | 7    | Pen      | 2    | 99.0     | SAVE20 | SUCCESS | $99.00     | $0.00    |
      | Headphones | 1    | Notebook | 4    | Notebook | 4    | 100.0    | SAVE20 | SUCCESS | $80.00     | $0.00    |
      | Backpack   | 1    | Notebook | 1    | Pen      | 2    | 49.0     | NONE   | SUCCESS | $49.00     | $5.00    |
      | Backpack   | 1    | Notebook | 1    | Notebook | 1    | 50.0     | NONE   | SUCCESS | $50.00     | $0.00    |
      | Backpack   | 1    | Notebook | 1    | Notebook | 2    | 55.0     | SAVE10 | SUCCESS | $49.50     | $5.00    |
      | Backpack   | 1    | Notebook | 2    | Pen      | 3    | 56.0     | SAVE10 | SUCCESS | $50.40     | $0.00    |

    @negative
    Examples: Unrecognized discount code

      | item1    | qty1 | item2    | qty2 | item3    | qty3 | subtotal | code    | result       | discounted | shipping |
      | Backpack | 1    | Notebook | 1    | Notebook | 1    | 50.0     | INVALID | Invalid code | $50.00     | $0.00    |