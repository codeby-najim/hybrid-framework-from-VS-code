package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Homepage Test Suite
 * 
 * Direct TestNG tests for Ashley Furniture homepage functionality
 * Tests homepage navigation, category access, and basic interactions
 */
public class HomepageTests extends BaseTest {

    private AshleyHomePage homePage;
    private ProductListPage productListPage;

    @BeforeClass
    public void setUp() {
        // Initialize page objects after driver is ready
        homePage = new AshleyHomePage(driver);
        productListPage = new ProductListPage(driver);
    }

    @Test(priority = 1, groups = {"smoke", "homepage"})
    public void testHomepageLoads() {
        // Navigate to homepage
        driver.get("https://www.ashleyfurniture.com/");
        
        // Verify homepage loaded
        Assert.assertTrue(homePage.isHomePageLoaded(),
                "Homepage should load successfully");
        Assert.assertTrue(homePage.isSearchBoxVisible(),
                "Search box should be visible");
    }

    @Test(priority = 2, groups = {"smoke", "homepage", "navigation"})
    public void testNavigateToLivingRoom() {
        homePage.clickLivingRoomCategory();
        
        // Verify navigation
        Assert.assertTrue(driver.getCurrentUrl().contains("living-room") ||
                        driver.getTitle().toLowerCase().contains("living"),
                "Should navigate to Living Room category");
    }

    @Test(priority = 3, groups = {"smoke", "homepage", "navigation"})
    public void testNavigateToBedroomCategory() {
        homePage.clickBedroomCategory();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("bedroom") ||
                        driver.getTitle().toLowerCase().contains("bedroom"),
                "Should navigate to Bedroom category");
    }

    @Test(priority = 4, groups = {"smoke", "homepage", "navigation"})
    public void testNavigateToDiningCategory() {
        homePage.clickDiningCategory();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("dining") ||
                        driver.getTitle().toLowerCase().contains("dining"),
                "Should navigate to Dining category");
    }

    @Test(priority = 5, groups = {"smoke", "homepage", "navigation"})
    public void testNavigateToSofasCategory() {
        homePage.clickSofasCategory();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("sofa") ||
                        driver.getTitle().toLowerCase().contains("sofa"),
                "Should navigate to Sofas category");
    }

    @Test(priority = 6, groups = {"smoke", "homepage", "navigation"})
    public void testNavigateToSectionalsCategory() {
        homePage.clickSectionalsCategory();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("sectional") ||
                        driver.getTitle().toLowerCase().contains("sectional"),
                "Should navigate to Sectionals category");
    }

    @Test(priority = 7, groups = {"regression", "homepage", "navigation"})
    public void testNavigateToSaleSection() {
        homePage.clickSaleSection();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("sale") ||
                        driver.getTitle().toLowerCase().contains("sale"),
                "Should navigate to Sale section");
    }

    @Test(priority = 8, groups = {"regression", "homepage", "navigation"})
    public void testNavigateToClearanceSection() {
        homePage.clickClearanceSection();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("clearance") ||
                        driver.getTitle().toLowerCase().contains("clearance"),
                "Should navigate to Clearance section");
    }

    @Test(priority = 9, groups = {"smoke", "homepage", "search"})
    public void testSearchFunctionality() {
        String searchTerm = "sofa";
        homePage.searchProduct(searchTerm);
        
        // Verify search results page loaded
        Assert.assertTrue(driver.getCurrentUrl().contains("search"),
                "Search results page should load");
    }

    @Test(priority = 10, groups = {"regression", "homepage"})
    public void testAccessCartIcon() {
        homePage.clickCart();
        
        // Verify cart page or cart opens
        Assert.assertTrue(driver.getCurrentUrl().contains("cart") ||
                        driver.getPageSource().contains("cart"),
                "Cart should be accessible");
    }

    @Test(priority = 11, groups = {"regression", "homepage"})
    public void testAccessWishlistIcon() {
        homePage.clickWishlist();
        
        // Verify wishlist page loads
        Assert.assertTrue(driver.getCurrentUrl().contains("wishlist"),
                "Wishlist page should load");
    }

    @Test(priority = 12, groups = {"regression", "homepage", "support"})
    public void testAccessStoreLocator() {
        homePage.clickStoreLocator();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("store") ||
                        driver.getPageSource().contains("store"),
                "Store Locator should be accessible");
    }

    @Test(priority = 13, groups = {"regression", "homepage", "support"})
    public void testAccessHelpSupport() {
        homePage.clickHelpSupport();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("help") ||
                        driver.getPageSource().contains("support"),
                "Help & Support should be accessible");
    }

    @Test(priority = 14, groups = {"regression", "homepage"})
    public void testAccessAboutUs() {
        homePage.clickAboutUs();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("about"),
                "About Us page should be accessible");
    }

    @Test(priority = 15, groups = {"regression", "homepage"})
    public void testNewsletterSubscription() {
        String email = "testuser@example.com";
        homePage.subscribeToNewsletter(email);
        
        // Verify subscription
        Assert.assertTrue(homePage.isSuccessMessageVisible(),
                "Newsletter subscription confirmation should display");
    }

    @Test(priority = 16, groups = {"regression", "homepage", "validation"})
    public void testInvalidNewsletterEmail() {
        String invalidEmail = "invalid-email";
        homePage.subscribeToNewsletter(invalidEmail);
        
        // Verify error message
        Assert.assertTrue(homePage.isErrorMessageVisible(),
                "Error message should display for invalid email");
    }

    @Test(priority = 17, groups = {"smoke", "homepage"})
    public void testGetCartItemCount() {
        int cartCount = homePage.getCartItemCount();
        
        Assert.assertTrue(cartCount >= 0,
                "Cart item count should be retrievable");
    }

    @Test(priority = 18, groups = {"regression", "homepage"})
    public void testHomepageTitleCorrect() {
        String title = driver.getTitle();
        
        Assert.assertTrue(title.toLowerCase().contains("ashley") || 
                        title.toLowerCase().contains("furniture"),
                "Homepage title should contain Ashley Furniture");
    }

    @Test(priority = 19, groups = {"regression", "homepage"})
    public void testHomepageLogoClickable() {
        homePage.clickHomeLogo();
        
        // Should navigate to homepage
        Assert.assertTrue(driver.getCurrentUrl().contains("ashleyfurniture"),
                "Clicking logo should stay on Ashley Furniture site");
    }

    @Test(priority = 20, groups = {"regression", "homepage"})
    public void testBannerDisplaysOnHomepage() {
        Assert.assertTrue(homePage.isBannerVisible(),
                "Banner should display on homepage");
    }
}
        homePage.searchForProduct("Sample Product");
        assert homePage.isProductDisplayed("Sample Product") : "Product not found in search results";
    }

    @Test(priority = 4)
    public void verifyAddToCartFunctionality() {
        homePage.addToCart("Sample Product");
        assert homePage.isProductInCart("Sample Product") : "Product not added to cart";
    }

    @Test(priority = 5)
    public void verifyUserCanLogout() {
        homePage.logout();
        assert homePage.isUserLoggedOut() : "User is not logged out";
    }

    @Test(priority = 6)
    public void verifyFooterLinks() {
        assert homePage.isFooterLinkDisplayed("Privacy Policy") : "Privacy Policy link is not displayed";
        assert homePage.isFooterLinkDisplayed("Terms of Service") : "Terms of Service link is not displayed";
    }

    @Test(priority = 7)
    public void verifyContactUsLink() {
        homePage.clickContactUs();
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl.contains("contact") : "Navigation to contact page failed";
    }

    @Test(priority = 8)
    public void verifyAboutUsLink() {
        homePage.clickAboutUs();
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl.contains("about") : "Navigation to about page failed";
    }

    @Test(priority = 9)
    public void verifyNewsletterSubscription() {
        homePage.subscribeToNewsletter("test@example.com");
        assert homePage.isSubscriptionSuccessful() : "Newsletter subscription failed";
    }

    @Test(priority = 10)
    public void verifySocialMediaLinks() {
        assert homePage.isSocialMediaLinkDisplayed("Facebook") : "Facebook link is not displayed";
        assert homePage.isSocialMediaLinkDisplayed("Twitter") : "Twitter link is not displayed";
    }
}