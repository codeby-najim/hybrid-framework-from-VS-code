package com.framework.tests;

import org.testng.annotations.Test;
import com.framework.base.BaseTest;
import com.framework.pages.ProductPage;

public class ProductTests extends BaseTest {
    ProductPage productPage;

    @Test(priority = 1)
    public void verifyProductAdditionToCart() {
        productPage = new ProductPage(driver);
        productPage.selectProduct("Product Name");
        productPage.addToCart();
        // Add assertions to verify product is added to cart
    }

    @Test(priority = 2)
    public void verifyProductRemovalFromCart() {
        productPage = new ProductPage(driver);
        productPage.removeProduct("Product Name");
        // Add assertions to verify product is removed from cart
    }

    @Test(priority = 3)
    public void verifyProductDetails() {
        productPage = new ProductPage(driver);
        productPage.viewProductDetails("Product Name");
        // Add assertions to verify product details
    }

    @Test(priority = 4)
    public void verifyProductSearchFunctionality() {
        productPage = new ProductPage(driver);
        productPage.searchProduct("Product Name");
        // Add assertions to verify search results
    }

    @Test(priority = 5)
    public void verifyProductSorting() {
        productPage = new ProductPage(driver);
        productPage.sortProducts("Price: Low to High");
        // Add assertions to verify sorting
    }

    @Test(priority = 6)
    public void verifyProductFiltering() {
        productPage = new ProductPage(driver);
        productPage.filterProducts("Category");
        // Add assertions to verify filtering
    }

    @Test(priority = 7)
    public void verifyProductQuantityUpdate() {
        productPage = new ProductPage(driver);
        productPage.updateProductQuantity("Product Name", 2);
        // Add assertions to verify quantity update
    }

    @Test(priority = 8)
    public void verifyProductReviewSubmission() {
        productPage = new ProductPage(driver);
        productPage.submitProductReview("Product Name", "Great product!", 5);
        // Add assertions to verify review submission
    }

    @Test(priority = 9)
    public void verifyWishlistFunctionality() {
        productPage = new ProductPage(driver);
        productPage.addToWishlist("Product Name");
        // Add assertions to verify product is added to wishlist
    }

    @Test(priority = 10)
    public void verifyCompareProductsFunctionality() {
        productPage = new ProductPage(driver);
        productPage.compareProducts("Product Name 1", "Product Name 2");
        // Add assertions to verify comparison results
    }
}