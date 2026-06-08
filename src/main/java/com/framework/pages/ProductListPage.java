package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class ProductListPage {
    private WebDriver driver;

    @FindBy(css = "div[class*='product-card']")
    private List<WebElement> productCards;

    @FindBy(xpath = "//h3[contains(@class, 'product-title')]")
    private List<WebElement> productTitles;

    @FindBy(css = "span[class*='price']")
    private List<WebElement> productPrices;

    @FindBy(xpath = "//select[@id='sort']")
    private WebElement sortDropdown;

    @FindBy(xpath = "//input[@name='price_min']")
    private WebElement minPriceFilter;

    @FindBy(xpath = "//input[@name='price_max']")
    private WebElement maxPriceFilter;

    @FindBy(xpath = "//button[contains(text(), 'Apply')]")
    private WebElement applyFilterButton;

    @FindBy(xpath = "//input[@name='color']")
    private List<WebElement> colorFilters;

    @FindBy(xpath = "//input[@name='material']")
    private List<WebElement> materialFilters;

    @FindBy(css = "button[class*='add-to-cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(css = "button[class*='wishlist-btn']")
    private List<WebElement> wishlistButtons;

    @FindBy(css = "div[class*='no-products']")
    private WebElement noProductsMessage;

    public ProductListPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getProductCount() {
        return productCards.size();
    }

    public void sortBy(String sortOption) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(sortOption);
    }

    public void filterByPriceRange(String minPrice, String maxPrice) {
        minPriceFilter.clear();
        minPriceFilter.sendKeys(minPrice);
        maxPriceFilter.clear();
        maxPriceFilter.sendKeys(maxPrice);
        applyFilterButton.click();
    }

    public void selectColorFilter(int colorIndex) {
        if (colorIndex < colorFilters.size()) {
            colorFilters.get(colorIndex).click();
        }
    }

    public void selectMaterialFilter(int materialIndex) {
        if (materialIndex < materialFilters.size()) {
            materialFilters.get(materialIndex).click();
        }
    }

    public void clickAddToCartForProduct(int productIndex) {
        if (productIndex < addToCartButtons.size()) {
            addToCartButtons.get(productIndex).click();
        }
    }

    public void clickWishlistForProduct(int productIndex) {
        if (productIndex < wishlistButtons.size()) {
            wishlistButtons.get(productIndex).click();
        }
    }

    public void clickProductByIndex(int productIndex) {
        if (productIndex < productCards.size()) {
            productCards.get(productIndex).click();
        }
    }

    public String getProductTitleByIndex(int productIndex) {
        if (productIndex < productTitles.size()) {
            return productTitles.get(productIndex).getText();
        }
        return "";
    }

    public String getProductPriceByIndex(int productIndex) {
        if (productIndex < productPrices.size()) {
            return productPrices.get(productIndex).getText();
        }
        return "";
    }

    public boolean areProductsDisplayed() {
        return productCards.size() > 0;
    }

    public boolean isNoProductsMessageShown() {
        try {
            return noProductsMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getAllProductTitles() {
        List<String> titles = new java.util.ArrayList<>();
        for (WebElement title : productTitles) {
            titles.add(title.getText());
        }
        return titles;
    }
}
