Feature: Checkout Functionality

  Scenario: Successful Checkout
    Given I am on the checkout page
    When I enter valid shipping information
    And I select a payment method
    And I confirm the order
    Then I should see a confirmation message

  Scenario: Checkout with Missing Shipping Information
    Given I am on the checkout page
    When I leave the shipping information blank
    And I select a payment method
    And I confirm the order
    Then I should see an error message for missing shipping information

  Scenario: Checkout with Invalid Payment Method
    Given I am on the checkout page
    When I enter valid shipping information
    And I select an invalid payment method
    And I confirm the order
    Then I should see an error message for invalid payment method

  Scenario: Checkout with Empty Cart
    Given I am on the checkout page
    When I attempt to confirm the order with an empty cart
    Then I should see an error message indicating the cart is empty

  Scenario: Checkout with Discount Code
    Given I am on the checkout page
    When I enter a valid discount code
    And I confirm the order
    Then I should see the discounted total price

  Scenario: Checkout with Expired Discount Code
    Given I am on the checkout page
    When I enter an expired discount code
    And I confirm the order
    Then I should see an error message for expired discount code

  Scenario: Checkout with Multiple Items
    Given I have multiple items in my cart
    When I proceed to checkout
    And I enter valid shipping information
    And I select a payment method
    And I confirm the order
    Then I should see a confirmation message for multiple items

  Scenario: Checkout with Different Shipping Address
    Given I am on the checkout page
    When I enter a different shipping address
    And I select a payment method
    And I confirm the order
    Then I should see a confirmation message with the new shipping address

  Scenario: Checkout and Return to Shopping
    Given I am on the checkout page
    When I decide to return to shopping
    Then I should be redirected to the home page

  Scenario: Checkout with Terms and Conditions Not Accepted
    Given I am on the checkout page
    When I enter valid shipping information
    And I select a payment method
    And I do not accept the terms and conditions
    And I confirm the order
    Then I should see an error message for not accepting terms and conditions