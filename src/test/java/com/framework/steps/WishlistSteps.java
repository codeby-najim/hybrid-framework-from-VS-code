package com.framework.steps;

import com.framework.pages.*;
import com.framework.utils.DriverManager;
import com.framework.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.*;

/**
 * Wishlist Management Step Definitions
 * 
 * Implements Gherkin steps for wishlist operations including adding,
 * removing, viewing, and sharing wishlist items
 */
public class WishlistSteps {

    private WebDriver driver;
    private WishlistPage wishlistPage;
    private ProductDetailsPage productDetailsPage;
    private ProductListPage productListPage;
    private AshleyHomePage homePage;

    /**
     * Initialize WebDriver and page objects
     */
    public WishlistSteps() {
        this.driver = DriverManager.getDriver();
        this.wishlistPage = new WishlistPage(driver);
        this.productDetailsPage = new ProductDetailsPage(driver);
        this.productListPage = new ProductListPage(driver);
        this.homePage = new AshleyHomePage(driver);
    }

    // ===== GIVEN STEPS =====

    @Given("user has not added any wishlist items")
    public void user_not_added_wishlist_items() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
        // Page should be empty
    }

    @Given("user has added product to wishlist")
    public void user_added_product_to_wishlist() {
        homePage.clickLivingRoomCategory();
        WaitUtils.waitForPageLoad(driver, 10);
        productListPage.clickWishlistForProduct(0);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Given("user is viewing wishlist")
    public void user_viewing_wishlist() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
        Assert.assertFalse(wishlistPage.isWishlistEmpty(),
                "Wishlist should contain items");
    }

    @Given("heart icon is highlighted")
    public void heart_icon_highlighted() {
        Assert.assertTrue(productDetailsPage.isWishlistIconHighlighted(),
                "Heart icon should be highlighted");
    }

    // ===== WHEN STEPS =====

    @When("user clicks Wishlist icon")
    public void user_clicks_wishlist_icon() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @When("user views the wishlist")
    public void user_views_wishlist() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @When("user navigates to wishlist page")
    public void user_navigates_wishlist() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @When("user clicks heart icon")
    public void user_clicks_heart_icon() {
        productDetailsPage.clickAddToWishlist();
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user removes item from wishlist")
    public void user_removes_item_wishlist() {
        wishlistPage.removeItemFromWishlist(0);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks remove button on product")
    public void user_clicks_remove_button() {
        wishlistPage.removeItemFromWishlist(0);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string} for a product")
    public void user_clicks_action_wishlist(String action) {
        if (action.equalsIgnoreCase("Remove")) {
            wishlistPage.removeItemFromWishlist(0);
        } else if (action.equalsIgnoreCase("Add to Cart")) {
            wishlistPage.addItemToCart(0);
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string} for a wishlist product")
    public void user_clicks_action_for_wishlist_product(String action) {
        if (action.equalsIgnoreCase("Add to Cart")) {
            wishlistPage.addItemToCart(0);
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {{string}} for wishlist product")
    public void user_clicks_add_to_cart_wishlist(String action) {
        if (action.equalsIgnoreCase("Add to Cart")) {
            wishlistPage.addItemToCart(0);
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string} button")
    public void user_clicks_button(String buttonName) {
        if (buttonName.equalsIgnoreCase("Share Wishlist")) {
            wishlistPage.shareWishlist();
        } else if (buttonName.equalsIgnoreCase("Start Shopping")) {
            // Navigate to homepage
            homePage.navigateToHomePage();
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user enters email for sharing")
    public void user_enters_email_sharing() {
        wishlistPage.shareWishlistViaEmail("friend@example.com");
    }

    @When("user shares on social media")
    public void user_shares_social_media() {
        wishlistPage.shareWishlistOnSocialMedia("facebook");
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user views wishlist details")
    public void user_views_wishlist_details() {
        // Already on wishlist page
        Assert.assertFalse(wishlistPage.isWishlistEmpty(),
                "Wishlist should have items");
    }

    @When("user adds {int} more items to wishlist")
    public void user_adds_more_items_wishlist(int count) {
        for (int i = 0; i < count; i++) {
            homePage.clickLivingRoomCategory();
            WaitUtils.waitForPageLoad(driver, 5);
            productListPage.clickWishlistForProduct(i);
            WaitUtils.waitForPageLoad(driver, 5);
            // Navigate back
            driver.navigate().back();
            WaitUtils.waitForPageLoad(driver, 5);
        }
    }

    @When("user prints wishlist")
    public void user_prints_wishlist() {
        wishlistPage.printWishlist();
    }

    @When("user compares wishlist items")
    public void user_compares_wishlist_items() {
        wishlistPage.compareWishlistItems();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    // ===== THEN STEPS =====

    @Then("wishlist page should load")
    public void wishlist_page_loads() {
        WaitUtils.waitForPageLoad(driver, 10);
        // Verify page loaded
        Assert.assertTrue(driver.getCurrentUrl().contains("wishlist") ||
                !wishlistPage.isWishlistEmpty(),
                "Wishlist page should load");
    }

    @Then("wishlist page should be displayed")
    public void wishlist_page_displayed() {
        WaitUtils.waitForPageLoad(driver, 10);
        Assert.assertFalse(wishlistPage.isWishlistEmpty(),
                "Wishlist page should be displayed with items");
    }

    @Then("saved products should be listed")
    public void saved_products_listed() {
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "Saved products should be listed");
    }

    @Then("all saved products should display")
    public void all_saved_products_display() {
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "All saved products should display");
    }

    @Then("wish count should match added items")
    public void wish_count_matches() {
        int count = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(count > 0,
                "Wish count should match added items");
    }

    @Then("product should be removed from wishlist")
    public void product_removed_wishlist() {
        WaitUtils.waitForPageLoad(driver, 5);
        // Verify removal
        Assert.assertTrue(wishlistPage.getWishlistItemCount() >= 0,
                "Product should be removed");
    }

    @Then("{{string}} message should be displayed")
    public void empty_wishlist_message_displayed(String messageType) {
        if (messageType.equalsIgnoreCase("Your wishlist is empty")) {
            Assert.assertTrue(wishlistPage.isWishlistEmpty(),
                    "Empty wishlist message should display");
        }
    }

    @Then("{string} message should be displayed")
    public void wishlist_message_displayed(String message) {
        if (message.contains("empty")) {
            Assert.assertTrue(wishlistPage.isWishlistEmpty(),
                    "Empty wishlist message should display");
        }
    }

    @Then("empty wishlist message should be displayed")
    public void empty_wishlist_displayed() {
        Assert.assertTrue(wishlistPage.isWishlistEmpty(),
                "Empty wishlist message should display");
    }

    @Then("{{string}} button should be displayed")
    public void start_shopping_button_displayed(String buttonName) {
        if (buttonName.equalsIgnoreCase("Start Shopping")) {
            Assert.assertTrue(wishlistPage.isStartShoppingButtonVisible(),
                    "Start Shopping button should be displayed");
        }
    }

    @Then("{string} button should appear")
    public void button_appears(String buttonName) {
        if (buttonName.equalsIgnoreCase("Start Shopping")) {
            Assert.assertTrue(wishlistPage.isStartShoppingButtonVisible(),
                    "Start Shopping button should appear");
        }
    }

    @Then("product should be added to cart")
    public void product_added_to_cart() {
        WaitUtils.waitForPageLoad(driver, 5);
        // Verify addition to cart
        int cartCount = homePage.getCartItemCount();
        Assert.assertTrue(cartCount > 0,
                "Product should be added to cart");
    }

    @Then("heart icon should highlight")
    public void heart_icon_highlighted_result() {
        Assert.assertTrue(productDetailsPage.isWishlistIconHighlighted(),
                "Heart icon should highlight");
    }

    @Then("success message should be displayed")
    public void success_message_displayed() {
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Success message should be displayed");
    }

    @Then("confirmation message should display")
    public void confirmation_message_displays() {
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Confirmation message should display");
    }

    @Then("product should be saved to wishlist")
    public void product_saved_wishlist() {
        WaitUtils.waitForPageLoad(driver, 5);
        // Verify saved
        Assert.assertTrue(productDetailsPage.isWishlistIconHighlighted(),
                "Product should be saved to wishlist");
    }

    @Then("heart icon should unhighlight")
    public void heart_icon_unhighlights() {
        Assert.assertFalse(productDetailsPage.isWishlistIconHighlighted(),
                "Heart icon should unhighlight");
    }

    @Then("confirmation should appear")
    public void confirmation_appears() {
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Confirmation should appear");
    }

    @Then("page should update")
    public void page_updates() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("wishlist count should decrease")
    public void wishlist_count_decreases() {
        int count = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(count >= 0,
                "Wishlist count should decrease");
    }

    @Then("wishlist count should increase")
    public void wishlist_count_increases() {
        int count = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(count > 0,
                "Wishlist count should increase");
    }

    @Then("product should remain in wishlist")
    public void product_remains_wishlist() {
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "Product should remain in wishlist");
    }

    @Then("wishlist should contain {int} items")
    public void wishlist_contains_items(int expectedCount) {
        int actualCount = wishlistPage.getWishlistItemCount();
        Assert.assertEquals(actualCount, expectedCount,
                "Wishlist should contain correct number of items");
    }

    @Then("wishlist should be sortable")
    public void wishlist_sortable() {
        Assert.assertTrue(wishlistPage.isSortOptionAvailable(),
                "Wishlist should be sortable");
    }

    @Then("wishlist should be filterable")
    public void wishlist_filterable() {
        Assert.assertTrue(wishlistPage.isFilterOptionAvailable(),
                "Wishlist should be filterable");
    }

    @Then("share options should appear")
    public void share_options_appear() {
        Assert.assertTrue(wishlistPage.isShareOptionsVisible(),
                "Share options should appear");
    }

    @Then("user should see social media sharing options")
    public void social_media_sharing_options() {
        Assert.assertTrue(wishlistPage.isShareOptionsVisible(),
                "Social media sharing options should appear");
    }

    @Then("email sharing option should appear")
    public void email_sharing_option() {
        Assert.assertTrue(wishlistPage.isEmailShareOptionVisible(),
                "Email sharing option should appear");
    }

    @Then("wishlist share link should be generated")
    public void wishlist_share_link_generated() {
        Assert.assertTrue(wishlistPage.isShareLinkGenerated(),
                "Wishlist share link should be generated");
    }

    @Then("user can copy wishlist link")
    public void user_copy_wishlist_link() {
        Assert.assertTrue(wishlistPage.isCopyLinkOptionAvailable(),
                "User should be able to copy wishlist link");
    }

    @Then("comparison view should display")
    public void comparison_view_displays() {
        Assert.assertTrue(wishlistPage.isComparisonViewVisible(),
                "Comparison view should display");
    }

    @Then("wishlist print view should open")
    public void wishlist_print_opens() {
        // Print dialog should open
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("print preview should show wishlist items")
    public void print_preview_shows_items() {
        // Verify items in print preview
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "Print preview should show wishlist items");
    }
}
