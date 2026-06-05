Feature: Product Page - Adding items to cart
  As a customer
  I want to add products to my cart
  So that I can purchase them later

  Background:
    Given the user is on the product page

  Scenario Outline: Adding products twice to cart
    When the user adds <product> to the cart
    And the user adds same <product> to the cart
    Then the cart icon should display total count <cart_count>

    Examples:
      | product                        | cart_count |
      | "White Gold Plated Princess"   | 2          |
      | "Mens Cotton Jacket"           | 2          |

  Scenario Outline: Adding single product to cart
    When the user adds <product> to the cart
    Then the cart icon should display total count <cart_count>

    Examples:
      | product                                               | cart_count |
      | "MBJ Women's Solid Short Sleeve Boat Neck V"          | 1          |
      | "SanDisk SSD PLUS 1TB Internal SSD - SATA III 6 Gb/s" | 1          |

  Scenario: Adding multiple different products to cart
    When the user adds the following products to the cart:
      | Mens Cotton Jacket                         |
      | MBJ Women's Solid Short Sleeve Boat Neck V |
      | Mens Casual Slim Fit                       |
    Then the cart icon should display total count 3
    And all added products should be visible in the cart

  Scenario: Customer checks the price for the WD 2TB portable hard drive
    Given the user is on the product page
    When the user types "WD 2TB" in the search bar
    Then the user can see the product price