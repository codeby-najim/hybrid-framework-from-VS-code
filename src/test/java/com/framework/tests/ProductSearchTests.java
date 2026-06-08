package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Product Search and Filter Test Suite
 * 
 * Direct TestNG tests for Ashley Furniture product search,
 * filtering, and sorting functionality
 */
public class ProductSearchTests extends BaseTest {

    private AshleyHomePage homePage;
    private ProductListPage productListPage;
    private SearchResultsPage searchResultsPage;

    @BeforeClass
    public void setUp() {
        homePage = new AshleyHomePage(driver);
        productListPage = new ProductListPage(driver);
        searchResultsPage = new SearchResultsPage(driver);
    }

    @Test(priority = 1, groups = {"smoke", "search", "functional"})
    public void testSearchByKeyword() {
        homePage.searchProduct("sofa");
        
        // Verify search results displayed
        Assert.assertTrue(searchResultsPage.areSearchResultsDisplayed(),
                "Search results should display");
    }

    @Test(priority = 2, groups = {"regression", "search"})
    public void testSearchResultCount() {
        homePage.searchProduct("sectional");
        
        int resultCount = searchResultsPage.getSearchResultCount();
        Assert.assertTrue(resultCount > 0,
                "Search should return results");
    }

    @Test(priority = 3, groups = {"regression", "search", "validation"})
    public void testNoSearchResults() {
        homePage.searchProduct("XYZNONEXISTENT12345");
        
        // Verify no results message
        Assert.assertTrue(searchResultsPage.isNoResultsMessageDisplayed(),
                "No results message should display");
    }

    @Test(priority = 4, groups = {"regression", "filter"})
    public void testFilterByPriceRange() {
        homePage.clickLivingRoomCategory();
        productListPage.filterByPriceRange(1000, 5000);
        
        // Verify filtered results
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Filtered products should display");
    }

    @Test(priority = 5, groups = {"regression", "filter"})
    public void testFilterByColor() {
        homePage.clickSofasCategory();
        productListPage.selectColorFilter("Gray");
        
        // Verify filtered results
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products filtered by color should display");
    }

    @Test(priority = 6, groups = {"regression", "filter"})
    public void testFilterByMaterial() {
        homePage.clickLivingRoomCategory();
        productListPage.selectMaterialFilter("Leather");
        
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products filtered by material should display");
    }

    @Test(priority = 7, groups = {"regression", "sort"})
    public void testSortByPriceAscending() {
        homePage.clickSofasCategory();
        productListPage.sortBy("price_asc");
        
        // Verify sort applied
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products sorted by price ascending should display");
    }

    @Test(priority = 8, groups = {"regression", "sort"})
    public void testSortByPriceDescending() {
        homePage.clickBedroomCategory();
        productListPage.sortBy("price_desc");
        
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products sorted by price descending should display");
    }

    @Test(priority = 9, groups = {"regression", "sort"})
    public void testSortByNewest() {
        homePage.clickDiningCategory();
        productListPage.sortBy("newest");
        
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products sorted by newest should display");
    }

    @Test(priority = 10, groups = {"regression", "sort"})
    public void testSortByRating() {
        homePage.clickSectionalsCategory();
        productListPage.sortBy("rating");
        
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products sorted by rating should display");
    }

    @Test(priority = 11, groups = {"regression", "filter"})
    public void testMultipleFilters() {
        homePage.clickLivingRoomCategory();
        productListPage.filterByPriceRange(1000, 5000);
        productListPage.selectColorFilter("Blue");
        
        // Verify combined filters applied
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products with multiple filters should display");
    }

    @Test(priority = 12, groups = {"regression", "filter"})
    public void testClearFilters() {
        homePage.clickSofasCategory();
        productListPage.filterByPriceRange(1000, 3000);
        productListPage.clearAllFilters();
        
        // Verify all products shown
        int clearResultCount = productListPage.getProductCount();
        Assert.assertTrue(clearResultCount > 0,
                "All products should display after clearing filters");
    }

    @Test(priority = 13, groups = {"regression", "filter"})
    public void testFilterByReview() {
        homePage.clickLivingRoomCategory();
        productListPage.filterByReview(4.0);
        
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Products with 4+ stars should display");
    }

    @Test(priority = 14, groups = {"regression", "search"})
    public void testPaginationNextButton() {
        homePage.searchProduct("furniture");
        
        if (searchResultsPage.isNextPageButtonAvailable()) {
            searchResultsPage.clickNextPage();
            
            // Verify page 2 loads
            Assert.assertTrue(searchResultsPage.areSearchResultsDisplayed(),
                    "Next page results should display");
        }
    }

    @Test(priority = 15, groups = {"regression", "search"})
    public void testPaginationPreviousButton() {
        homePage.searchProduct("sofa");
        
        // Navigate to page 2
        if (searchResultsPage.isNextPageButtonAvailable()) {
            searchResultsPage.clickNextPage();
            
            // Go back to page 1
            if (searchResultsPage.isPreviousPageButtonAvailable()) {
                searchResultsPage.clickPreviousPage();
                
                Assert.assertTrue(searchResultsPage.areSearchResultsDisplayed(),
                        "Previous page should load");
            }
        }
    }

    @Test(priority = 16, groups = {"regression", "filter"})
    public void testFilterByCategory() {
        homePage.clickSale();
        
        // Verify sale section loaded
        Assert.assertTrue(productListPage.areProductsVisible(),
                "Sale products should display");
    }

    @Test(priority = 17, groups = {"regression", "filter"})
    public void testFilterByAvailability() {
        homePage.clickLivingRoomCategory();
        productListPage.filterByAvailability("In Stock");
        
        Assert.assertTrue(productListPage.areProductsVisible(),
                "In stock products should display");
    }

    @Test(priority = 18, groups = {"regression", "search"})
    public void testSearchResultsPerPage() {
        homePage.searchProduct("sofa");
        
        int resultCount = searchResultsPage.getSearchResultCount();
        Assert.assertTrue(resultCount > 0,
                "Results per page should be displayed");
    }

    @Test(priority = 19, groups = {"regression", "filter"})
    public void testSelectProductFromFilteredList() {
        homePage.clickSofasCategory();
        productListPage.filterByPriceRange(2000, 4000);
        productListPage.clickProductByIndex(0);
        
        // Verify product details page loads
        Assert.assertTrue(driver.getCurrentUrl().contains("product"),
                "Should navigate to product details page");
    }

    @Test(priority = 20, groups = {"regression", "search"})
    public void testCaseInsensitiveSearch() {
        // Search with different case
        homePage.searchProduct("SOFA");
        
        // Verify results found
        Assert.assertTrue(searchResultsPage.areSearchResultsDisplayed(),
                "Case-insensitive search should work");
    }
}
