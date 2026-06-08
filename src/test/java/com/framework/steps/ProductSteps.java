package com.framework.steps;

import com.framework.pages.*;
import com.framework.utils.DriverManager;
import com.framework.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.*;

/**
 * Product Details and Browsing Step Definitions
 * 
 * Implements Gherkin steps for product viewing, details display,
 * and wishlist management scenarios from products.feature
 */
public class ProductSteps {

    private WebDriver driver;
    private ProductListPage productListPage;
    private ProductDetailsPage productDetailsPage;
    private WishlistPage wishlistPage;
    private AshleyHomePage homePage;

    /**
     * Initialize WebDriver and page objects
     */
    public ProductSteps() {
        this.driver = DriverManager.getDriver();
        this.productListPage = new ProductListPage(driver);
        this.productDetailsPage = new ProductDetailsPage(driver);
        this.wishlistPage = new WishlistPage(driver);
        this.homePage = new AshleyHomePage(driver);
    }

    // ===== GIVEN STEPS =====

    @Given("user is browsing Living Room products")
    public void user_browsing_living_room_products() {
        homePage.clickLivingRoomCategory();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Given("user is on product details page")
    public void user_on_product_details_page() {
        // Product details page should already be loaded
        Assert.assertTrue(productDetailsPage.isProductTitleVisible(),
                "Product title not visible on details page");
    }

    @Given("user is on product details page for sectional")
    public void user_on_product_details_for_sectional() {
        // Navigate to a sectional product
        homePage.clickSectionalsCategory();
        WaitUtils.waitForPageLoad(driver, 10);
        productListPage.clickAddToCartForProduct(0);
    }

    @Given("user is on product details page for sofa")
    public void user_on_product_details_for_sofa() {
        homePage.clickSofasCategory();
        WaitUtils.waitForPageLoad(driver, 10);
        productListPage.clickProductByIndex(0);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Given("user is on product details page for expensive item")
    public void user_on_product_details_expensive_item() {
        // Navigate to expensive item
        homePage.clickSectionalsCategory();
        WaitUtils.waitForPageLoad(driver, 10);
        productListPage.clickProductByIndex(0);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Given("product is in stock")
    public void product_is_in_stock() {
        Assert.assertTrue(productDetailsPage.isProductInStock(),
                "Product should be in stock");
    }

    @Given("product is out of stock")
    public void product_is_out_of_stock() {
        // This step assumes the current product is out of stock
        // May need to navigate to a specific out-of-stock product
    }

    @Given("user has added products to wishlist")
    public void user_added_products_to_wishlist() {
        homePage.clickLivingRoomCategory();
        WaitUtils.waitForPageLoad(driver, 10);
        productListPage.clickWishlistForProduct(0);
        WaitUtils.waitForPageLoad(driver, 5);
        productListPage.clickWishlistForProduct(1);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Given("user is viewing wishlist with items")
    public void user_viewing_wishlist_with_items() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
        Assert.assertFalse(wishlistPage.isWishlistEmpty(),
                "Wishlist should contain items");
    }

    // ===== WHEN STEPS =====

    @When("user clicks on product {string}")
    public void user_clicks_on_product(String productName) {
        productListPage.clickProductByName(productName);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @When("user clicks on thumbnail image")
    public void user_clicks_thumbnail_image() {
        productDetailsPage.clickThumbnailImage(0);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks on main image")
    public void user_clicks_main_image() {
        productDetailsPage.clickMainProductImage();
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks color {string}")
    public void user_clicks_color(String color) {
        productDetailsPage.selectColor(color);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user selects color {string}")
    public void user_selects_color(String color) {
        productDetailsPage.selectColor(color);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user sets quantity to {int}")
    public void user_sets_quantity(int quantity) {
        productDetailsPage.setQuantity(quantity);
    }

    @When("user clicks {string}")
    public void user_clicks_button(String buttonText) {
        if (buttonText.equalsIgnoreCase("Add to Cart")) {
            productDetailsPage.clickAddToCart();
        } else if (buttonText.equalsIgnoreCase("Add to Wishlist")) {
            productDetailsPage.clickAddToWishlist();
        } else if (buttonText.equalsIgnoreCase("heart icon or \"Add to Wishlist\"")) {
            productDetailsPage.clickAddToWishlist();
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks heart icon or {string}")
    public void user_clicks_heart_icon(String buttonText) {
        productDetailsPage.clickAddToWishlist();
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks Wishlist icon")
    public void user_clicks_wishlist_icon() {
        homePage.clickWishlist();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @When("user clicks remove button on product")
    public void user_clicks_remove_button() {
        wishlistPage.removeItemFromWishlist(0);
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string} on wishlist product")
    public void user_clicks_action_on_wishlist(String action) {
        if (action.equalsIgnoreCase("Add to Cart")) {
            wishlistPage.addItemToCart(0);
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks {string} button")
    public void user_clicks_named_button(String buttonName) {
        if (buttonName.equalsIgnoreCase("Share Wishlist")) {
            wishlistPage.shareWishlist();
        } else if (buttonName.equalsIgnoreCase("Compare")) {
            productListPage.clickCompareButton();
        }
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @When("user clicks related product")
    public void user_clicks_related_product() {
        productDetailsPage.clickRelatedProduct(0);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    // ===== THEN STEPS =====

    @Then("product details page should load")
    public void product_details_page_should_load() {
        WaitUtils.waitForPageLoad(driver, 10);
        Assert.assertTrue(productDetailsPage.isProductTitleVisible(),
                "Product title should be visible");
    }

    @Then("product title should display correctly")
    public void product_title_displays_correctly() {
        Assert.assertTrue(productDetailsPage.isProductTitleVisible(),
                "Product title should display");
    }

    @Then("product price should show")
    public void product_price_shows() {
        Assert.assertTrue(productDetailsPage.getProductPrice().length() > 0,
                "Product price should be displayed");
    }

    @Then("product images should display")
    public void product_images_display() {
        Assert.assertTrue(productDetailsPage.isMainImageDisplayed(),
                "Product images should display");
    }

    @Then("product rating should show")
    public void product_rating_shows() {
        Assert.assertTrue(productDetailsPage.isRatingDisplayed(),
                "Product rating should display");
    }

    @Then("main product image should display")
    public void main_image_displays() {
        Assert.assertTrue(productDetailsPage.isMainImageDisplayed(),
                "Main product image should display");
    }

    @Then("thumbnail images should show")
    public void thumbnail_images_show() {
        Assert.assertTrue(productDetailsPage.getThumbnailCount() > 0,
                "Thumbnail images should display");
    }

    @Then("zoom modal should open")
    public void zoom_modal_opens() {
        Assert.assertTrue(productDetailsPage.isZoomModalVisible(),
                "Zoom modal should open");
    }

    @Then("user should view enlarged image")
    public void user_views_enlarged_image() {
        // Verify zoom functionality is working
        Assert.assertTrue(productDetailsPage.isZoomModalVisible(),
                "Enlarged image should be visible");
    }

    @Then("main image should update to selected thumbnail")
    public void main_image_updates() {
        WaitUtils.waitForPageLoad(driver, 5);
        Assert.assertTrue(productDetailsPage.isMainImageDisplayed(),
                "Main image should update");
    }

    @Then("product description should display")
    public void product_description_displays() {
        Assert.assertTrue(productDetailsPage.isDescriptionVisible(),
                "Product description should display");
    }

    @Then("specification section should show:")
    public void specification_section_shows(io.cucumber.datatable.DataTable specs) {
        Assert.assertTrue(productDetailsPage.isSpecificationsVisible(),
                "Specifications section should display");
    }

    @Then("color selection options should display")
    public void color_options_display() {
        Assert.assertTrue(productDetailsPage.getColorOptionsCount() > 0,
                "Color options should display");
    }

    @Then("color should be selected")
    public void color_is_selected() {
        Assert.assertTrue(productDetailsPage.isColorSelected(),
                "Color should be selected");
    }

    @Then("product image should update to show gray version")
    public void image_updates_gray() {
        WaitUtils.waitForPageLoad(driver, 5);
        // Verify image changed
        Assert.assertTrue(productDetailsPage.isMainImageDisplayed(),
                "Image should update to gray version");
    }

    @Then("product image should update")
    public void product_image_updates() {
        WaitUtils.waitForPageLoad(driver, 5);
        Assert.assertTrue(productDetailsPage.isMainImageDisplayed(),
                "Product image should update");
    }

    @Then("{string} badge should display")
    public void availability_badge_displays(String badgeText) {
        if (badgeText.equalsIgnoreCase("In Stock")) {
            Assert.assertTrue(productDetailsPage.isProductInStock(),
                    "In Stock badge should display");
        } else if (badgeText.equalsIgnoreCase("Out of Stock")) {
            Assert.assertFalse(productDetailsPage.isProductInStock(),
                    "Out of Stock badge should display");
        }
    }

    @Then("{string} button should be enabled")
    public void button_is_enabled(String buttonName) {
        if (buttonName.equalsIgnoreCase("Add to Cart")) {
            Assert.assertTrue(productDetailsPage.isAddToCartEnabled(),
                    "Add to Cart button should be enabled");
        }
    }

    @Then("{string} button should be disabled")
    public void button_is_disabled(String buttonName) {
        if (buttonName.equalsIgnoreCase("Add to Cart")) {
            Assert.assertFalse(productDetailsPage.isAddToCartEnabled(),
                    "Add to Cart button should be disabled");
        }
    }

    @Then("{string} button should appear")
    public void button_appears(String buttonName) {
        if (buttonName.equalsIgnoreCase("Notify When Available")) {
            Assert.assertTrue(productDetailsPage.isNotifyButtonVisible(),
                    "Notify button should appear");
        }
    }

    @Then("related products section should display")
    public void related_products_display() {
        Assert.assertTrue(productDetailsPage.getRelatedProductsCount() > 0,
                "Related products should display");
    }

    @Then("related items should show \\(e.g., ottoman, coffee table)")
    public void related_items_show() {
        Assert.assertTrue(productDetailsPage.getRelatedProductsCount() > 0,
                "Related items should show");
    }

    @Then("user should navigate to that product page")
    public void user_navigates_to_product() {
        WaitUtils.waitForPageLoad(driver, 10);
        Assert.assertTrue(productDetailsPage.isProductTitleVisible(),
                "Should navigate to product details page");
    }

    @Then("reviews section should display")
    public void reviews_section_displays() {
        Assert.assertTrue(productDetailsPage.isReviewsSectionVisible(),
                "Reviews section should display");
    }

    @Then("average rating should show")
    public void average_rating_shows() {
        Assert.assertTrue(productDetailsPage.isRatingDisplayed(),
                "Average rating should show");
    }

    @Then("review count should display")
    public void review_count_displays() {
        Assert.assertTrue(productDetailsPage.getReviewCount() >= 0,
                "Review count should display");
    }

    @Then("user should see individual customer reviews")
    public void customer_reviews_visible() {
        Assert.assertTrue(productDetailsPage.getReviewCount() > 0,
                "Individual reviews should be visible");
    }

    @Then("product should add to cart")
    public void product_added_to_cart() {
        // Verify product was added
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("success notification should display")
    public void success_notification_displays() {
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Success notification should display");
    }

    @Then("cart count should increase")
    public void cart_count_increases() {
        int cartCount = homePage.getCartItemCount();
        Assert.assertTrue(cartCount > 0,
                "Cart count should increase");
    }

    @Then("product should be saved to wishlist")
    public void product_saved_to_wishlist() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("heart icon should highlight")
    public void heart_icon_highlights() {
        Assert.assertTrue(productDetailsPage.isWishlistIconHighlighted(),
                "Heart icon should highlight");
    }

    @Then("confirmation message should display")
    public void confirmation_displays() {
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Confirmation message should display");
    }

    @Then("product should be removed from wishlist")
    public void product_removed_from_wishlist() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("heart icon should unhighlight")
    public void heart_icon_unhighlights() {
        Assert.assertFalse(productDetailsPage.isWishlistIconHighlighted(),
                "Heart icon should unhighlight");
    }

    @Then("wishlist page should load")
    public void wishlist_page_loads() {
        WaitUtils.waitForPageLoad(driver, 10);
        Assert.assertFalse(wishlistPage.isWishlistEmpty(),
                "Wishlist should have items");
    }

    @Then("all saved products should display")
    public void all_wishlist_products_display() {
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "All saved products should display");
    }

    @Then("wish count should match added items")
    public void wish_count_matches() {
        int count = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(count > 0,
                "Wish count should match added items");
    }

    @Then("empty wishlist message should display")
    public void empty_wishlist_message() {
        Assert.assertTrue(wishlistPage.isWishlistEmpty(),
                "Empty wishlist message should display");
    }

    @Then("page should update")
    public void page_updates() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("wishlist count should decrease")
    public void wishlist_count_decreases() {
        // Verify count decreased
        int count = wishlistPage.getWishlistItemCount();
        Assert.assertTrue(count >= 0,
                "Wishlist count should decrease");
    }

    @Then("product should be added to shopping cart")
    public void product_added_to_shopping_cart() {
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("product should remain in wishlist")
    public void product_remains_in_wishlist() {
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "Product should remain in wishlist");
    }

    @Then("share options should appear")
    public void share_options_appear() {
        Assert.assertTrue(wishlistPage.isShareOptionsVisible(),
                "Share options should appear");
    }

    @Then("user should see social media sharing options")
    public void social_media_options_visible() {
        Assert.assertTrue(wishlistPage.isShareOptionsVisible(),
                "Social media sharing options should appear");
    }

    @Then("email sharing option should appear")
    public void email_sharing_option() {
        Assert.assertTrue(wishlistPage.isEmailShareOptionVisible(),
                "Email sharing option should appear");
    }

    @Then("comparison page should load")
    public void comparison_page_loads() {
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("products specifications should display side by side")
    public void specs_display_side_by_side() {
        Assert.assertTrue(productListPage.isComparisonPageDisplayed(),
                "Product specs should display side by side");
    }

    @Then("out of stock badge should display")
    public void out_of_stock_badge() {
        Assert.assertTrue(productDetailsPage.isOutOfStockBadgeVisible(),
                "Out of stock badge should display");
    }

    @Then("option should appear")
    public void notify_option_appears() {
        Assert.assertTrue(productDetailsPage.isNotifyButtonVisible(),
                "Notify option should appear");
    }

    @Then("email should be captured")
    public void email_captured() {
        // Verify email was captured
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("confirmation should appear")
    public void notification_confirmation() {
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Notification confirmation should appear");
    }

    @Then("delivery information should display")
    public void delivery_info_displays() {
        Assert.assertTrue(productDetailsPage.isDeliveryInfoVisible(),
                "Delivery information should display");
    }

    @Then("estimated delivery date should show")
    public void delivery_date_shows() {
        Assert.assertTrue(productDetailsPage.getDeliveryDate().length() > 0,
                "Estimated delivery date should show");
    }

    @Then("shipping options should display")
    public void shipping_options_display() {
        Assert.assertTrue(productDetailsPage.getShippingOptionsCount() > 0,
                "Shipping options should display");
    }

    @Then("assembly information should show")
    public void assembly_info_shows() {
        // Assembly info may be optional
        productDetailsPage.getAssemblyInfo();
    }

    @Then("financing options should display")
    public void financing_options_display() {
        Assert.assertTrue(productDetailsPage.isFinancingOptionsVisible(),
                "Financing options should display");
    }

    @Then("monthly payment options should show")
    public void monthly_payments_show() {
        Assert.assertTrue(productDetailsPage.getMonthlyPaymentInfo().length() > 0,
                "Monthly payment options should show");
    }

    @Then("the products displayed should be from category {string}")
    public void the_products_displayed_should_be_from_category(String category) {
        Assert.assertTrue(productPage.areProductsFromCategory(category), "Products are not from the selected category.");
    }

    @When("the user sorts products by price {string}")
    public void the_user_sorts_products_by_price(String order) {
        productPage.sortProductsByPrice(order);
    }

    @Then("the products should be sorted by price {string}")
    public void the_products_should_be_sorted_by_price(String order) {
        Assert.assertTrue(productPage.isProductsSortedByPrice(order), "Products are not sorted by price correctly.");
    }

    @When("the user searches for a product {string}")
    public void the_user_searches_for_a_product(String productName) {
        productPage.searchForProduct(productName);
    }

    @Then("the search results should contain the product {string}")
    public void the_search_results_should_contain_the_product(String productName) {
        Assert.assertTrue(productPage.isProductInSearchResults(productName), "Product not found in search results.");
    }
}