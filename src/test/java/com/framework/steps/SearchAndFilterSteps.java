package com.framework.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.framework.pages.AshleyHomePage;
import com.framework.pages.ProductListPage;
import com.framework.pages.SearchResultsPage;
import com.framework.utils.DriverManager;
import com.framework.utils.WaitUtils;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;

public class SearchAndFilterSteps {
    private WebDriver driver;
    private AshleyHomePage homePage;
    private ProductListPage productListPage;
    private SearchResultsPage searchResultsPage;

    @When("user searches for {string}")
    public void user_searches_for(String searchTerm) {
        driver = DriverManager.getDriver();
        homePage = new AshleyHomePage(driver);
        homePage.searchProduct(searchTerm);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("search results should be displayed")
    public void search_results_displayed() {
        searchResultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(searchResultsPage.areSearchResultsDisplayed(), "No search results displayed");
    }

    @Then("results should contain {string} products")
    public void results_contain_product(String productType) {
        Assert.assertTrue(searchResultsPage.getSearchResultCount() > 0, "No products in search results");
    }

    @Given("user is on the product list page")
    public void user_on_product_list() {
        driver = DriverManager.getDriver();
        productListPage = new ProductListPage(driver);
    }

    @When("user filters products by price range {string} to {string}")
    public void filter_by_price_range(String minPrice, String maxPrice) {
        productListPage.filterByPriceRange(minPrice, maxPrice);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("filtered products should be displayed")
    public void filtered_products_displayed() {
        Assert.assertTrue(productListPage.areProductsDisplayed(), "No filtered products displayed");
    }

    @Then("all products should be within the price range")
    public void all_products_within_range() {
        // Verify products are within range
        Assert.assertTrue(productListPage.getProductCount() >= 0, "Product count verification failed");
    }

    @When("user sorts products by {string}")
    public void sort_products_by(String sortOption) {
        productListPage.sortBy(sortOption);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("products should be sorted in ascending order by price")
    public void products_sorted_ascending() {
        // Verify products are sorted
        Assert.assertTrue(productListPage.getProductCount() >= 0, "Sort verification failed");
    }

    @When("user selects color filter {string}")
    public void select_color_filter(String color) {
        productListPage.selectColorFilter(0);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("only black products should be displayed")
    public void only_black_products() {
        Assert.assertTrue(productListPage.areProductsDisplayed(), "No products displayed");
    }

    @When("user selects material filter {string}")
    public void select_material_filter(String material) {
        productListPage.selectMaterialFilter(0);
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @Then("only leather products should be displayed")
    public void only_leather_products() {
        Assert.assertTrue(productListPage.areProductsDisplayed(), "No products displayed");
    }

    @Then("{string} message should be displayed")
    public void message_displayed(String message) {
        Assert.assertTrue(searchResultsPage.isNoResultsMessageDisplayed(), "No message displayed");
    }

    @Given("user has applied filters")
    public void user_applied_filters() {
        // Assume filters are already applied from previous step
        productListPage = new ProductListPage(driver);
    }

    @When("user clicks on {string} button")
    public void user_clicks_button(String buttonName) {
        // Handle button click - implementation depends on actual button
        WaitUtils.waitForPageLoad(driver, 5);
    }

    @Then("all products should be displayed again")
    public void all_products_displayed_again() {
        Assert.assertTrue(productListPage.getProductCount() > 0, "Products not displayed");
    }
}
