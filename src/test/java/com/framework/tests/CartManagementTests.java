package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.*;
import com.framework.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Shopping Cart Management Test Suite
 * 
 * Direct TestNG tests for Ashley Furniture shopping cart operations
 * Tests add to cart, quantity updates, total calculations, and checkout flow
 */
public class CartManagementTests extends BaseTest {

    private AshleyHomePage homePage;
    private ProductListPage productListPage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;

    @BeforeClass
    public void setUp() {
        homePage = new AshleyHomePage(driver);
        productListPage = new ProductListPage(driver);
        productDetailsPage = new ProductDetailsPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test(priority = 1, groups = {"smoke", "cart", "critical"})
    public void testAddProductToCartFromListing() {
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        
        // Verify product added
        int cartCount = homePage.getCartItemCount();
        Assert.assertTrue(cartCount > 0,
                "Product should be added to cart");
    }

    @Test(priority = 2, groups = {"smoke", "cart", "critical"})
    public void testAddProductToCartFromDetails() {
        homePage.clickLivingRoomCategory();
        productListPage.clickProductByIndex(0);
        productDetailsPage.clickAddToCart();
        
        // Verify added to cart
        Assert.assertTrue(productDetailsPage.isSuccessMessageVisible(),
                "Success message should display");
    }

    @Test(priority = 3, groups = {"smoke", "cart", "critical"})
    public void testViewCart() {
        homePage.clickCart();
        
        // Verify cart page loads
        Assert.assertTrue(cartPage.isCartPageLoaded(),
                "Cart page should load");
    }

    @Test(priority = 4, groups = {"regression", "cart", "critical"})
    public void testUpdateCartItemQuantity() {
        // Add item first
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        homePage.clickCart();
        
        // Update quantity
        cartPage.updateItemQuantity(0, 2);
        
        // Verify quantity updated
        Assert.assertTrue(cartPage.getItemQuantity(0) == 2,
                "Item quantity should be updated to 2");
    }

    @Test(priority = 5, groups = {"regression", "cart"})
    public void testRemoveItemFromCart() {
        // Add multiple items
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        productListPage.clickAddToCartForProduct(1);
        homePage.clickCart();
        
        int initialCount = cartPage.getCartItemCount();
        cartPage.removeItemFromCart(0);
        
        // Verify item removed
        Assert.assertTrue(cartPage.getCartItemCount() < initialCount,
                "Item should be removed from cart");
    }

    @Test(priority = 6, groups = {"regression", "cart"})
    public void testCalculateSubtotal() {
        homePage.clickCart();
        
        String subtotal = cartPage.getSubtotal();
        Assert.assertTrue(subtotal.length() > 0 && subtotal.contains("$"),
                "Subtotal should be calculated");
    }

    @Test(priority = 7, groups = {"regression", "cart"})
    public void testCalculateTax() {
        homePage.clickCart();
        
        String tax = cartPage.getTax();
        Assert.assertTrue(tax.length() > 0 && tax.contains("$"),
                "Tax should be calculated");
    }

    @Test(priority = 8, groups = {"regression", "cart"})
    public void testCalculateTotal() {
        homePage.clickCart();
        
        String total = cartPage.getTotal();
        Assert.assertTrue(total.length() > 0 && total.contains("$"),
                "Total should be calculated");
    }

    @Test(priority = 9, groups = {"regression", "cart"})
    public void testApplyCouponCode() {
        homePage.clickCart();
        
        String couponCode = ConfigReader.getProperty("coupon.code.valid");
        cartPage.applyCoupon(couponCode);
        
        // Verify coupon applied
        Assert.assertTrue(cartPage.isCouponApplied(),
                "Coupon code should be applied");
    }

    @Test(priority = 10, groups = {"regression", "cart", "validation"})
    public void testApplyInvalidCoupon() {
        homePage.clickCart();
        
        cartPage.applyCoupon("INVALIDCODE123");
        
        // Verify error message
        Assert.assertTrue(cartPage.getErrorMessage().length() > 0,
                "Error message should display for invalid coupon");
    }

    @Test(priority = 11, groups = {"regression", "cart"})
    public void testEmptyCart() {
        homePage.clickCart();
        
        // Remove all items
        while (cartPage.getCartItemCount() > 0) {
            cartPage.removeItemFromCart(0);
        }
        
        // Verify empty cart message
        Assert.assertTrue(cartPage.isCartEmpty(),
                "Empty cart message should display");
    }

    @Test(priority = 12, groups = {"regression", "cart"})
    public void testContinueShopping() {
        homePage.clickCart();
        cartPage.continueShopping();
        
        // Verify navigation to homepage
        Assert.assertTrue(homePage.isHomePageLoaded(),
                "Should navigate back to homepage");
    }

    @Test(priority = 13, groups = {"regression", "cart"})
    public void testSaveItemToWishlist() {
        homePage.clickCart();
        
        if (cartPage.getCartItemCount() > 0) {
            cartPage.saveItemToWishlist(0);
            
            // Verify saved to wishlist
            Assert.assertTrue(cartPage.isSuccessMessageVisible(),
                    "Save to wishlist confirmation should display");
        }
    }

    @Test(priority = 14, groups = {"regression", "cart"})
    public void testViewRecommendedProducts() {
        homePage.clickCart();
        
        // Verify recommended products section
        Assert.assertTrue(cartPage.isRecommendedProductsVisible(),
                "Recommended products should display");
    }

    @Test(priority = 15, groups = {"regression", "cart"})
    public void testDetectBundleDeal() {
        homePage.clickCart();
        
        // Check if bundle deals are shown
        Assert.assertTrue(cartPage.areBundleDealsAvailable(),
                "Bundle deals should be available");
    }

    @Test(priority = 16, groups = {"regression", "cart"})
    public void testSelectShippingMethod() {
        homePage.clickCart();
        
        // Verify shipping options available
        Assert.assertTrue(cartPage.isStandardShippingAvailable(),
                "Shipping options should be available");
    }

    @Test(priority = 17, groups = {"regression", "cart"})
    public void testUpdateMultipleQuantities() {
        // Add multiple items
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        productListPage.clickAddToCartForProduct(1);
        homePage.clickCart();
        
        // Update quantities
        cartPage.updateItemQuantity(0, 2);
        cartPage.updateItemQuantity(1, 3);
        
        // Verify updates
        Assert.assertTrue(cartPage.getItemQuantity(0) == 2,
                "First item quantity should be 2");
        Assert.assertTrue(cartPage.getItemQuantity(1) == 3,
                "Second item quantity should be 3");
    }

    @Test(priority = 18, groups = {"regression", "cart"})
    public void testGetCartItemCount() {
        homePage.clickCart();
        
        int count = cartPage.getCartItemCount();
        Assert.assertTrue(count >= 0,
                "Cart item count should be retrievable");
    }

    @Test(priority = 19, groups = {"regression", "cart", "critical"})
    public void testProceedToCheckout() {
        // Add item to cart
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        homePage.clickCart();
        
        // Proceed to checkout
        cartPage.proceedToCheckout();
        
        // Verify navigation to checkout
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"),
                "Should navigate to checkout page");
    }

    @Test(priority = 20, groups = {"regression", "cart"})
    public void testCartPersistence() {
        // Add item to cart
        homePage.clickSofasCategory();
        productListPage.clickAddToCartForProduct(0);
        
        int cartCountBefore = homePage.getCartItemCount();
        
        // Navigate away and back
        driver.get("https://www.ashleyfurniture.com/");
        
        // Verify cart still has item
        int cartCountAfter = homePage.getCartItemCount();
        Assert.assertTrue(cartCountBefore == cartCountAfter,
                "Cart should persist across page navigation");
    }
}
