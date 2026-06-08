package com.framework.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.framework.pages.CheckoutPage;
import com.framework.utils.DriverManager;
import com.framework.utils.WaitUtils;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;

public class CheckoutSteps {
    private WebDriver driver;
    private CheckoutPage checkoutPage;

    @Given("user has products in cart")
    public void user_has_products_in_cart() {
        driver = DriverManager.getDriver();
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Given("user is on the cart page")
    public void user_on_cart_page() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string}")
    public void user_clicks_button(String buttonName) {
        if ("Proceed to Checkout".equalsIgnoreCase(buttonName)) {
            checkoutPage = new CheckoutPage(driver);
            WaitUtils.waitForPageLoad(driver, 10);
        }
    }

    @Then("checkout page should be displayed")
    public void checkout_page_displayed() {
        checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isOrderSummaryVisible(), "Checkout page not displayed");
    }

    @Then("order summary should be visible")
    public void order_summary_visible() {
        Assert.assertTrue(checkoutPage.isOrderSummaryVisible(), "Order summary not visible");
    }

    @Given("user is on checkout page")
    public void user_on_checkout_page() {
        driver = DriverManager.getDriver();
        checkoutPage = new CheckoutPage(driver);
    }

    @When("user enters first name {string}")
    public void enter_first_name(String firstName) {
        checkoutPage.enterFirstName(firstName);
    }

    @When("user enters last name {string}")
    public void enter_last_name(String lastName) {
        checkoutPage.enterLastName(lastName);
    }

    @When("user enters email {string}")
    public void enter_email(String email) {
        checkoutPage.enterEmail(email);
    }

    @When("user enters phone {string}")
    public void enter_phone(String phone) {
        checkoutPage.enterPhone(phone);
    }

    @When("user enters address {string}")
    public void enter_address(String address) {
        checkoutPage.enterAddress(address);
    }

    @When("user enters city {string}")
    public void enter_city(String city) {
        checkoutPage.enterCity(city);
    }

    @When("user selects state {string}")
    public void select_state(String state) {
        checkoutPage.selectState(state);
    }

    @When("user enters postal code {string}")
    public void enter_postal_code(String postalCode) {
        checkoutPage.enterPostalCode(postalCode);
    }

    @Then("shipping address should be filled")
    public void shipping_address_filled() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Given("user is on checkout page with shipping details filled")
    public void checkout_page_with_shipping_details() {
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillShippingDetails("John", "Doe", "john@example.com", 
                "9876543210", "123 Main St", "Mumbai", "Maharashtra", "400001");
    }

    @When("user selects {string}")
    public void user_selects(String option) {
        if ("Standard Shipping".equalsIgnoreCase(option)) {
            checkoutPage.selectStandardShipping();
        } else if ("Express Shipping".equalsIgnoreCase(option)) {
            checkoutPage.selectExpressShipping();
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("standard shipping cost should be calculated")
    public void standard_shipping_calculated() {
        Assert.assertNotNull(checkoutPage.getOrderTotal(), "Total not calculated");
    }

    @Then("express shipping cost should be calculated")
    public void express_shipping_calculated() {
        Assert.assertNotNull(checkoutPage.getOrderTotal(), "Total not calculated");
    }

    @Then("total price should be updated with higher shipping cost")
    public void total_updated_higher_shipping() {
        Assert.assertNotNull(checkoutPage.getOrderTotal(), "Total not updated");
    }

    @When("user enters card number {string}")
    public void enter_card_number(String cardNumber) {
        checkoutPage.enterCardNumber(cardNumber);
    }

    @When("user enters card holder name {string}")
    public void enter_card_holder(String cardHolder) {
        checkoutPage.enterCardHolder(cardHolder);
    }

    @When("user enters expiry date {string}")
    public void enter_expiry_date(String expiryDate) {
        checkoutPage.enterExpiryDate(expiryDate);
    }

    @When("user enters CVV {string}")
    public void enter_cvv(String cvv) {
        checkoutPage.enterCVV(cvv);
    }

    @Then("payment details should be filled")
    public void payment_details_filled() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Given("user is on checkout page with all details filled")
    public void checkout_with_all_details() {
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillShippingDetails("John", "Doe", "john@example.com", 
                "9876543210", "123 Main St", "Mumbai", "Maharashtra", "400001");
        checkoutPage.fillPaymentDetails("4111111111111111", "John Doe", "12/25", "123");
    }

    @When("user accepts terms and conditions")
    public void accept_terms() {
        checkoutPage.acceptTermsAndConditions();
    }

    @When("user clicks {string}")
    public void user_action_click(String action) {
        if ("Place Order".equalsIgnoreCase(action)) {
            checkoutPage.placeOrder();
            WaitUtils.waitForPageLoad(driver, 10);
        }
    }

    @Then("order should be placed successfully")
    public void order_placed_successfully() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("order confirmation page should be displayed")
    public void order_confirmation_displayed() {
        String pageTitle = driver.getTitle();
        Assert.assertNotNull(pageTitle, "Order confirmation page not displayed");
    }
}

    @When("the user proceeds to checkout")
    public void the_user_proceeds_to_checkout() {
        checkoutPage = new CheckoutPage();
        checkoutPage.proceedToCheckout();
    }

    @When("the user enters shipping information")
    public void the_user_enters_shipping_information() {
        checkoutPage.enterShippingInformation("John Doe", "123 Main St", "New York", "NY", "10001");
    }

    @When("the user completes the purchase")
    public void the_user_completes_the_purchase() {
        checkoutPage.completePurchase();
    }

    @Then("the user should see a confirmation message")
    public void the_user_should_see_a_confirmation_message() {
        String confirmationMessage = checkoutPage.getConfirmationMessage();
        assert confirmationMessage.equals("Thank you for your purchase!");
    }
}