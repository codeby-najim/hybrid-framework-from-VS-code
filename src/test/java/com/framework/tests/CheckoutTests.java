package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.*;
import com.framework.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Guest Checkout Test Suite
 * 
 * Direct TestNG tests for Ashley Furniture guest checkout flow
 * Tests shipping, payment, and order placement without login
 */
public class CheckoutTests extends BaseTest {

    private AshleyHomePage homePage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private ProductListPage productListPage;

    @BeforeClass
    public void setUp() {
        homePage = new AshleyHomePage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        productListPage = new ProductListPage(driver);
    }

    @Test(priority = 1, groups = {"smoke", "checkout", "critical"})
    public void testCheckoutPageLoads() {
        // Add product to cart and proceed to checkout
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        homePage.clickCart();
        cartPage.proceedToCheckout();
        
        // Verify checkout page loaded
        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Checkout page should load");
    }

    @Test(priority = 2, groups = {"smoke", "checkout", "critical"})
    public void testOrderSummaryDisplays() {
        // Verify order summary is visible
        Assert.assertTrue(checkoutPage.isOrderSummaryVisible(),
                "Order summary should display");
    }

    @Test(priority = 3, groups = {"regression", "checkout", "critical"})
    public void testFillShippingDetails() {
        String firstName = ConfigReader.getProperty("guest.first.name");
        String lastName = ConfigReader.getProperty("guest.last.name");
        String email = ConfigReader.getProperty("guest.email");
        String phone = ConfigReader.getProperty("guest.phone");
        String address = ConfigReader.getProperty("guest.street.address");
        String city = ConfigReader.getProperty("guest.city");
        String state = ConfigReader.getProperty("guest.state");
        String zipCode = ConfigReader.getProperty("guest.zip.code");
        
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterEmail(email);
        checkoutPage.enterPhone(phone);
        checkoutPage.enterAddress(address);
        checkoutPage.enterCity(city);
        checkoutPage.selectState(state);
        checkoutPage.enterPostalCode(zipCode);
        
        // Verify fields were filled
        Assert.assertTrue(checkoutPage.isFirstNameFilled(),
                "First name should be filled");
        Assert.assertTrue(checkoutPage.isLastNameFilled(),
                "Last name should be filled");
    }

    @Test(priority = 4, groups = {"regression", "checkout", "critical"})
    public void testSelectStandardShipping() {
        checkoutPage.selectStandardShipping();
        
        // Verify shipping method selected
        Assert.assertTrue(checkoutPage.isStandardShippingSelected(),
                "Standard shipping should be selected");
    }

    @Test(priority = 5, groups = {"regression", "checkout", "critical"})
    public void testSelectExpressShipping() {
        checkoutPage.selectExpressShipping();
        
        Assert.assertTrue(checkoutPage.isExpressShippingSelected(),
                "Express shipping should be selected");
    }

    @Test(priority = 6, groups = {"regression", "checkout", "critical"})
    public void testSelectOvernightShipping() {
        // Verify overnight option exists
        Assert.assertTrue(checkoutPage.isOvernightShippingAvailable(),
                "Overnight shipping option should be available");
    }

    @Test(priority = 7, groups = {"regression", "checkout", "critical"})
    public void testBillingAddressSameAsShipping() {
        checkoutPage.selectBillingAddressSameAsShipping();
        
        Assert.assertTrue(checkoutPage.isBillingAddressSameAsShipping(),
                "Billing address should be same as shipping");
    }

    @Test(priority = 8, groups = {"regression", "checkout", "critical"})
    public void testEnterPaymentDetails() {
        String cardNumber = ConfigReader.getProperty("payment.card.valid");
        String cardHolder = ConfigReader.getProperty("payment.card.holder");
        String expiryDate = ConfigReader.getProperty("payment.expiry.date");
        String cvv = ConfigReader.getProperty("payment.cvv");
        
        checkoutPage.enterCardNumber(cardNumber);
        checkoutPage.enterCardHolder(cardHolder);
        checkoutPage.enterExpiryDate(expiryDate);
        checkoutPage.enterCVV(cvv);
        
        Assert.assertTrue(checkoutPage.isCardNumberFilled(),
                "Card number should be filled");
    }

    @Test(priority = 9, groups = {"regression", "checkout", "critical"})
    public void testAcceptTermsAndConditions() {
        checkoutPage.acceptTermsAndConditions();
        
        Assert.assertTrue(checkoutPage.isTermsAccepted(),
                "Terms and conditions should be accepted");
    }

    @Test(priority = 10, groups = {"smoke", "checkout", "critical"})
    public void testPlaceOrder() {
        // Verify place order button is enabled
        Assert.assertTrue(checkoutPage.isPlaceOrderButtonEnabled(),
                "Place Order button should be enabled");
        
        // Click place order
        checkoutPage.placeOrder();
    }

    @Test(priority = 11, groups = {"regression", "checkout", "validation"})
    public void testValidateRequiredFields() {
        // Try to checkout without filling fields
        checkoutPage.clickPlaceOrderButton();
        
        // Verify validation errors
        Assert.assertTrue(checkoutPage.getErrorMessage().length() > 0,
                "Validation errors should display");
    }

    @Test(priority = 12, groups = {"regression", "checkout", "validation"})
    public void testEmailValidation() {
        checkoutPage.enterEmail("invalid-email");
        checkoutPage.clickPlaceOrderButton();
        
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("email") ||
                        checkoutPage.getErrorMessage().contains("Email"),
                "Email validation error should display");
    }

    @Test(priority = 13, groups = {"regression", "checkout", "validation"})
    public void testPhoneValidation() {
        checkoutPage.enterPhone("123");
        checkoutPage.clickPlaceOrderButton();
        
        // Should show validation error for invalid phone
        Assert.assertTrue(checkoutPage.getErrorMessage().length() > 0,
                "Phone validation error should display");
    }

    @Test(priority = 14, groups = {"regression", "checkout", "validation"})
    public void testZipCodeValidation() {
        checkoutPage.enterPostalCode("123");
        checkoutPage.clickPlaceOrderButton();
        
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("zip") ||
                        checkoutPage.getErrorMessage().contains("postal"),
                "Zip code validation error should display");
    }

    @Test(priority = 15, groups = {"regression", "checkout"})
    public void testApplyPromoCode() {
        String promoCode = ConfigReader.getProperty("coupon.code.valid");
        cartPage.applyCoupon(promoCode);
        
        // Verify coupon applied
        Assert.assertTrue(cartPage.isCouponApplied(),
                "Promo code should be applied");
    }

    @Test(priority = 16, groups = {"regression", "checkout"})
    public void testCalculateTotals() {
        // Get calculated totals
        String subtotal = cartPage.getSubtotal();
        String tax = cartPage.getTax();
        String total = cartPage.getTotal();
        
        Assert.assertTrue(subtotal.length() > 0,
                "Subtotal should be calculated");
        Assert.assertTrue(tax.length() > 0,
                "Tax should be calculated");
        Assert.assertTrue(total.length() > 0,
                "Total should be calculated");
    }

    @Test(priority = 17, groups = {"regression", "checkout", "critical"})
    public void testOrderConfirmation() {
        // After order placement
        // Verify confirmation page or number
        Assert.assertTrue(checkoutPage.isOrderConfirmationVisible(),
                "Order confirmation should be visible");
    }

    @Test(priority = 18, groups = {"regression", "checkout"})
    public void testDeliveryInstructions() {
        String instructions = "Please leave at front door";
        checkoutPage.enterDeliveryInstructions(instructions);
        
        // Verify instructions entered
        Assert.assertTrue(checkoutPage.getDeliveryInstructions().length() > 0,
                "Delivery instructions should be captured");
    }

    @Test(priority = 19, groups = {"regression", "checkout"})
    public void testEditShippingAddress() {
        // Verify edit button available
        Assert.assertTrue(checkoutPage.isEditShippingAvailable(),
                "Edit shipping address button should be available");
    }

    @Test(priority = 20, groups = {"regression", "checkout"})
    public void testGuestCheckoutNoLogin() {
        // Verify no login form present
        Assert.assertFalse(checkoutPage.isLoginFormVisible(),
                "Login form should not be visible in guest checkout");
    }
}
    }

    @Test(priority = 2)
    public void testCheckoutWithEmptyShippingInfo() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.enterShippingInformation("", "", "", "", "");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), "Error message not displayed for empty shipping info");
    }

    @Test(priority = 3)
    public void testCheckoutWithInvalidZipCode() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "City", "State", "InvalidZip");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), "Error message not displayed for invalid zip code");
    }

    @Test(priority = 4)
    public void testCheckoutWithMissingProduct() {
        homePage.navigateToCheckoutPage();
        Assert.assertTrue(checkoutPage.isNoProductMessageDisplayed(), "No product message not displayed");
    }

    @Test(priority = 5)
    public void testCheckoutWithMultipleProducts() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product 1");
        productPage.addToCart();
        productPage.selectProduct("Sample Product 2");
        productPage.addToCart();
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "City", "State", "12345");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Purchase was not successful for multiple products");
    }

    @Test(priority = 6)
    public void testCheckoutWithDifferentShippingAddress() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.enterShippingInformation("Jane Doe", "456 Another St", "Another City", "Another State", "67890");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Purchase was not successful with different shipping address");
    }

    @Test(priority = 7)
    public void testCheckoutWithPromoCode() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.enterPromoCode("PROMO123");
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "City", "State", "12345");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Purchase was not successful with promo code");
    }

    @Test(priority = 8)
    public void testCheckoutWithGiftCard() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.enterGiftCard("GIFT123");
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "City", "State", "12345");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Purchase was not successful with gift card");
    }

    @Test(priority = 9)
    public void testCheckoutWithDifferentPaymentMethod() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.selectPaymentMethod("Credit Card");
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "City", "State", "12345");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Purchase was not successful with different payment method");
    }

    @Test(priority = 10)
    public void testCheckoutWithTermsAndConditions() {
        homePage.navigateToProductPage();
        productPage.selectProduct("Sample Product");
        productPage.addToCart();
        checkoutPage.acceptTermsAndConditions();
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "City", "State", "12345");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(), "Purchase was not successful after accepting terms and conditions");
    }
}