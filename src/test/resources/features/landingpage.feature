Feature: Landing Page
  As a user
  I want to access the webshop landing page
  So that I can start shopping

  Scenario: Successfully reach landing page
    Given I navigate to the landing page
    Then I should see the landing page URL

  Scenario: Verify all products button
    Given I navigate to the landing page
    When I click all products button
    Then All products are displayed in product page

  Scenario: Navigate to Shop page
    Given user is on the webshop home page
    When user clicks on Shop tab
    Then user should be on Shop page

  Scenario: Navigate to About page
    Given user is on the webshop home page
    When user clicks on About tab
    Then user should be on About page

  Scenario: Navigate to Checkout page
    Given user is on the webshop home page
    When user clicks on Checkout tab
    Then user should be on Checkout page
