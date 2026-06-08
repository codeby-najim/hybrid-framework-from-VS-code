@regression @critical @functional @ui
Feature: Guest Checkout and Order Placement
  As a customer
  I want to complete my purchase as a guest
  So that I can receive my furniture without creating an account

  Background:
    Given user has items in cart
    And user navigates to checkout

  @smoke @checkout
  Scenario: Checkout page loads with order summary
    Then checkout page should display
    And order summary should be visible
    And item details should show correct prices
    And subtotal and total should display

  @smoke @checkout
  Scenario: Guest checkout is default option
    When user lands on checkout page
    Then "Guest Checkout" should be selected by default
    And no login form should appear
    And checkout form should display shipping fields

  @checkout @functional
  Scenario: Fill shipping address information
    When user enters first name "John"
    And user enters last name "Doe"
    And user enters email "john.doe@example.com"
    And user enters phone number "555-123-4567"
    And user enters street address "123 Main Street"
    And user enters city "Phoenix"
    And user selects state "Arizona"
    And user enters zip code "85001"
    Then all shipping fields should be populated
    And user should see "Continue to Shipping Method" button

  @checkout @functional
  Scenario: Select standard shipping option
    Given user has filled shipping address
    When user selects "Standard Shipping (5-7 business days)"
    Then shipping cost should display as "$49.99"
    And order total should update
    And estimated delivery date should show

  @checkout @functional
  Scenario: Select express shipping option
    Given user has filled shipping address
    When user selects "Express Shipping (2-3 business days)"
    Then shipping cost should display as "$149.99"
    And order total should update with new shipping
    And estimated delivery should be 2-3 days

  @checkout @functional
  Scenario: Select overnight shipping option
    Given user has filled shipping address
    When user selects "Overnight Shipping (Next Business Day)"
    Then shipping cost should display as "$249.99"
    And order total should recalculate
    And delivery should be next business day

  @checkout @functional
  Scenario: Enter billing address same as shipping
    Given user has selected shipping method
    When user checks "Billing address same as shipping"
    Then billing address section should not appear
    And form should proceed to payment method

  @checkout @functional
  Scenario: Enter different billing address
    Given user has selected shipping method
    When user unchecks "Billing address same as shipping"
    Then billing address form should appear
    When user fills billing address with different location
    Then billing details should be captured

  @checkout @functional
  Scenario: Enter credit card payment information
    Given user is on payment page
    When user enters credit card number "4532010412844532"
    And user enters card holder name "John Doe"
    And user enters expiry date "12/26"
    And user enters CVV "123"
    Then payment details should be accepted
    And card should validate successfully

  @checkout @negative
  Scenario: Reject invalid credit card number
    Given user is on payment page
    When user enters invalid credit card "1234567890123456"
    And user tries to proceed
    Then error message should display
    And "Invalid card number" message should show

  @checkout @functional
  Scenario: Apply promotional code at checkout
    Given user is on checkout page
    When user enters promotional code "FURNITURE15"
    And user clicks "Apply"
    Then discount should apply to order total
    And discount amount should display
    And new total should show savings

  @checkout @functional
  Scenario: Add special delivery instructions
    Given user is on checkout page
    When user clicks "Add Delivery Instructions"
    Then text area should appear for instructions
    When user enters "Please call before delivery" in instructions
    Then instructions should be saved

  @checkout @functional
  Scenario: Review order before placing
    Given user is on order review page
    Then all order details should display:
      | Item           |
      | Shipping info  |
      | Billing info   |
      | Shipping cost  |
      | Subtotal       |
      | Tax            |
      | Total amount   |

  @smoke @checkout
  Scenario: Place order successfully
    Given user has filled all required fields
    And user has accepted terms and conditions
    When user clicks "Place Order"
    Then order should process successfully
    And order confirmation page should display
    And order number should generate
    And confirmation email notification should appear

  @checkout @functional
  Scenario: Order confirmation displays order number
    Given user has successfully placed order
    Then order confirmation page should show
    And order number should be displayed prominently
    And customer email should display
    And estimated delivery date should show

  @checkout @negative
  Scenario: Validation errors for missing required fields
    Given user is on checkout page
    When user clicks "Place Order" without filling required fields
    Then validation errors should display
    And first name error should show
    And email error should show
    And address error should show
    And form should not submit

  @checkout @negative
  Scenario: Invalid email format handling
    Given user is on checkout page
    When user enters email "notanemail"
    And user tries to proceed
    Then email validation error should display
    And "Please enter valid email" message should appear

  @checkout @functional
  Scenario: Multiple items checkout
    Given cart contains multiple different products
    And user proceeds to checkout
    Then all cart items should display in order summary
    And each item should show quantity and price
    And total should reflect all items

  @checkout @functional
  Scenario: Inventory check prevents overselling
    Given product has only 2 units in stock
    And user has 3 units in cart
    When user proceeds to checkout
    Then system should notify of limited stock
    And user should adjust quantity to available stock
    Or user can proceed with available quantity only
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