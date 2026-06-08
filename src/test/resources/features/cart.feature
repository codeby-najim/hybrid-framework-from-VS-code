@regression @functional @ui @critical
Feature: Shopping Cart Management and Operations
  As a customer
  I want to manage items in my shopping cart
  So that I can proceed with purchase

  Background:
    Given user is on the Ashley Furniture homepage
    And page is fully loaded

  @smoke @cart
  Scenario: Add product to cart from product listing
    Given user is viewing Living Room products
    When user clicks "Add to Cart" button on first product
    Then product should be added to cart successfully
    And success notification should appear
    And cart item count should increase

  @smoke @cart
  Scenario: View cart after adding items
    Given user has added a product to cart
    When user clicks on shopping cart icon
    Then cart page should load
    And added product should display in cart
    And product details should be correct

  @cart @functional
  Scenario: Update product quantity in cart
    Given user is viewing cart with one item
    And item has default quantity of 1
    When user changes quantity to 3
    And user clicks Update
    Then product quantity should update to 3
    And total price should recalculate
    And subtotal should reflect new quantity

  @cart @functional
  Scenario: Remove item from cart
    Given user is viewing cart with multiple items
    And cart contains 3 items
    When user clicks Remove button for first item
    Then item should be removed from cart
    And cart item count should decrease
    And total price should recalculate

  @cart @functional
  Scenario: Cart calculates totals correctly
    Given user has added products to cart with prices:
      | Product | Price  |
      | Sofa    | $2500  |
      | Chair   | $1500  |
    When user views cart
    Then subtotal should be $4000
    And tax should be calculated correctly
    And shipping cost should display
    And total should be correct

  @cart @functional
  Scenario: Continue shopping from cart
    Given user is on cart page
    When user clicks "Continue Shopping" button
    Then user should return to product listing page
    And products should be displayed

  @cart @functional
  Scenario: Apply coupon code
    Given user is viewing cart with items
    When user enters coupon code "SUMMER20" in coupon field
    And user clicks "Apply Coupon"
    Then discount should be applied to cart
    And discount amount should display
    And total price should be reduced

  @cart @negative
  Scenario: Invalid coupon code handling
    Given user is viewing cart with items
    When user enters invalid coupon code "INVALID123"
    And user clicks "Apply Coupon"
    Then error message should display
    And "Coupon code not valid" message should appear
    And cart total should remain unchanged

  @cart @functional
  Scenario: View empty cart
    Given user cart is empty
    When user navigates to cart page
    Then empty cart message should display
    And "Continue Shopping" button should be visible
    And checkout button should be disabled

  @cart @functional
  Scenario: Save item to wishlist from cart
    Given user is viewing cart
    When user clicks "Save for Later" on a cart item
    Then item should move to wishlist
    And success message should display
    And cart item count should decrease

  @cart @functional
  Scenario: Proceed to checkout from cart
    Given user has items in cart
    And user is on cart page
    When user clicks "Proceed to Checkout" button
    Then checkout page should load
    And order summary should display
    And checkout form should appear

  @cart @functional
  Scenario: Update shipping address in cart
    Given user is on cart page
    When user clicks "Change Shipping Address"
    Then address selection dialog should appear
    When user selects new address
    Then shipping cost should recalculate
    And total should update

  @cart @functional
  Scenario: Select shipping method from cart
    Given user is on cart page
    When user selects "Standard Shipping (5-7 business days)"
    Then shipping cost should be $49.99
    And total should update
    When user selects "Express Shipping (2-3 business days)"
    Then shipping cost should be $149.99
    And total should recalculate

  @cart @functional
  Scenario: Display product recommendations
    Given user has items in cart
    And user is viewing cart page
    Then recommended products section should display
    And recommended items should be related to cart contents

  @cart @functional
  Scenario: Bundle deal detection in cart
    Given user has added sofa to cart for "$2500"
    And matching ottoman is recommended for "$400"
    When user adds recommended ottoman
    Then bundle savings message should appear
    And discount should apply
    And total should reflect savings
