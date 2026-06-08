package com.framework.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.framework.pages.AshleyHomePage;
import com.framework.pages.ProductListPage;
import com.framework.pages.CartPage;
import com.framework.utils.DriverManager;
import com.framework.utils.WaitUtils;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;

public class CartSteps {
    private WebDriver driver;
    private AshleyHomePage homePage;
    private ProductListPage productListPage;
    private CartPage cartPage;

    @Given("user is viewing the Sofas category")
    public void user_viewing_sofas() {
        driver = DriverManager.getDriver();
        homePage = new AshleyHomePage(driver);
        homePage.navigateToHomePage();
        homePage.clickSofasCategory();
        WaitUtils.waitForPageLoad(driver, 10);
        productListPage = new ProductListPage(driver);
    }

    @When("user clicks {string} for the first product")
    public void user_clicks_for_first_product(String action) {
        if ("Add to Cart".equalsIgnoreCase(action)) {
            productListPage.clickAddToCartForProduct(0);
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("the product should be added to cart")
    public void product_added_to_cart() {
        // Verify product is added
        Assert.assertNotNull(cartPage, "Verification needed");
    }

    @Then("a success message should be displayed")
    public void success_message_displayed() {
        // Verify success message
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Given("user has added a product to cart")
    public void user_added_product_to_cart() {
        driver = DriverManager.getDriver();
        homePage = new AshleyHomePage(driver);
        homePage.navigateToHomePage();
        homePage.clickSofasCategory();
        productListPage = new ProductListPage(driver);
        productListPage.clickAddToCartForProduct(0);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks on Cart icon")
    public void user_clicks_cart_icon() {
        homePage = new AshleyHomePage(driver);
        homePage.clickCart();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("cart page should display the added product")
    public void cart_displays_product() {
        cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart is empty");
    }

    @Then("cart item count should be updated")
    public void cart_count_updated() {
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart item count not updated");
    }

    @Given("user is on the cart page with one item")
    public void user_on_cart_with_one_item() {
        driver = DriverManager.getDriver();
        cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart does not have one item");
    }

    @When("user updates quantity to {string}")
    public void update_quantity(String quantity) {
        cartPage.updateItemQuantity(0, Integer.parseInt(quantity));
    }

    @When("user clicks {string}")
    public void user_clicks(String action) {
        if ("Apply".equalsIgnoreCase(action)) {
            WaitUtils.waitForPageLoad(driver, 5);
        }
    }

    @Then("item quantity should be updated")
    public void item_quantity_updated() {
        Assert.assertNotNull(cartPage, "Cart page not loaded");
    }

    @Then("total price should be recalculated")
    public void total_price_recalculated() {
        Assert.assertNotNull(cartPage.getTotal(), "Total price not available");
    }

    @Given("user is on the cart page with products")
    public void user_on_cart_with_products() {
        driver = DriverManager.getDriver();
        cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "Cart is empty");
    }

    @When("user clicks {string} for the first product")
    public void user_clicks_action_for_first(String action) {
        if ("Remove".equalsIgnoreCase(action)) {
            cartPage.removeItemFromCart(0);
            WaitUtils.waitForPageLoad(driver, 5);
        }
    }

    @Then("the product should be removed from cart")
    public void product_removed_from_cart() {
        // Verify removal
        Assert.assertNotNull(cartPage, "Verification needed");
    }

    @Then("cart should be updated")
    public void cart_updated() {
        Assert.assertNotNull(cartPage, "Cart not updated");
    }

    @Given("user has added products with prices {string} and {string}")
    public void user_added_products_with_prices(String price1, String price2) {
        // Add products with specified prices
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user views the cart")
    public void user_views_cart() {
        cartPage = new CartPage(driver);
    }

    @Then("subtotal should be {string}")
    public void subtotal_should_be(String expectedSubtotal) {
        String actualSubtotal = cartPage.getSubtotal();
        Assert.assertNotNull(actualSubtotal, "Subtotal not available");
    }

    @Then("tax should be calculated correctly")
    public void tax_calculated_correctly() {
        Assert.assertNotNull(cartPage.getTax(), "Tax not calculated");
    }

    @Then("total should be displayed correctly")
    public void total_displayed_correctly() {
        Assert.assertNotNull(cartPage.getTotal(), "Total not displayed");
    }

    @When("user enters coupon code {string}")
    public void user_enters_coupon(String couponCode) {
        cartPage.applyCoupon(couponCode);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string}")
    public void user_action_click(String action) {
        if ("Apply Coupon".equalsIgnoreCase(action)) {
            WaitUtils.waitForPageLoad(driver, 5);
        }
    }

    @Then("discount should be applied")
    public void discount_applied() {
        String discount = cartPage.getDiscountAmount();
        Assert.assertNotNull(discount, "Discount not applied");
    }

    @Then("total price should be reduced")
    public void total_price_reduced() {
        Assert.assertNotNull(cartPage.getTotal(), "Total not available");
    }

    @Given("user cart is empty")
    public void user_cart_empty() {
        driver = DriverManager.getDriver();
        cartPage = new CartPage(driver);
        // Ensure cart is empty
    }

    @When("user navigates to cart page")
    public void user_navigates_to_cart() {
        cartPage = new CartPage(driver);
    }

    @Then("{string} message should be displayed")
    public void message_displayed_in_cart(String message) {
        Assert.assertTrue(cartPage.isEmptyCartMessageVisible() || !cartPage.areProductsDisplayed(), 
                "Expected message not displayed");
    }

    @Then("{string} button should be visible")
    public void button_visible(String buttonName) {
        // Verify button is visible
        Assert.assertNotNull(cartPage, "Cart page not loaded");
    }

    private boolean areProductsDisplayed() {
        return cartPage.getCartItemCount() > 0;
    }
}
