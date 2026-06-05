Feature: Checkout Page - Cart Verification
  As a customer
  I want to view my cart on the checkout page
  So that I can verify what I'm purchasing

  Background:
    Given the user is on the product page

  Scenario: Verify multiple products appear in cart
    When the user adds the following products to the cart:
      | Mens Cotton Jacket                         |
      | MBJ Women's Solid Short Sleeve Boat Neck V |
      | Mens Casual Slim Fit                       |
    Then all added products should be visible in the cart

  Scenario: Verify single product appears in cart
    When the user adds "White Gold Plated Princess" to the cart
    Then all added products should be visible in the cart

  Scenario: Verify products with apostrophes are normalized
    When the user adds "John Hardy Women's Legends Naga Gold & Silver Dragon Station Chain Bracelet" to the cart
    Then all added products should be visible in the cart