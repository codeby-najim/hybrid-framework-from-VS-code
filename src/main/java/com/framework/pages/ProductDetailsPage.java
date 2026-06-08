package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage {
    private WebDriver driver;

    @FindBy(css = "h1[class*='product-title']")
    private WebElement productTitle;

    @FindBy(css = "span[class*='product-price']")
    private WebElement productPrice;

    @FindBy(css = "span[class*='rating']")
    private WebElement productRating;

    @FindBy(xpath = "//p[contains(@class, 'description')]")
    private WebElement productDescription;

    @FindBy(xpath = "//div[@id='product-images']//img")
    private WebElement productImage;

    @FindBy(xpath = "//select[@id='color']")
    private WebElement colorSelector;

    @FindBy(xpath = "//select[@id='size']")
    private WebElement sizeSelector;

    @FindBy(xpath = "//input[@id='quantity']")
    private WebElement quantityInput;

    @FindBy(xpath = "//button[contains(text(), 'Add to Cart')]")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[contains(text(), 'Add to Wishlist')]")
    private WebElement addToWishlistButton;

    @FindBy(xpath = "//div[@class='specification']")
    private WebElement specifications;

    @FindBy(xpath = "//div[@class='reviews']")
    private WebElement reviewsSection;

    @FindBy(xpath = "//span[@class='in-stock']")
    private WebElement inStockLabel;

    @FindBy(xpath = "//span[@class='out-of-stock']")
    private WebElement outOfStockLabel;

    @FindBy(xpath = "//button[contains(text(), 'Write a Review')]")
    private WebElement writeReviewButton;

    @FindBy(xpath = "//div[@class='pricing-info']")
    private WebElement pricingInfo;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getProductTitle() {
        return productTitle.getText();
    }

    public String getProductPrice() {
        return productPrice.getText();
    }

    public String getProductRating() {
        try {
            return productRating.getText();
        } catch (Exception e) {
            return "No rating";
        }
    }

    public String getProductDescription() {
        return productDescription.getText();
    }

    public void selectColor(String colorValue) {
        selectDropdownOption(colorSelector, colorValue);
    }

    public void selectSize(String sizeValue) {
        selectDropdownOption(sizeSelector, sizeValue);
    }

    public void setQuantity(int quantity) {
        quantityInput.clear();
        quantityInput.sendKeys(String.valueOf(quantity));
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public void clickAddToWishlist() {
        addToWishlistButton.click();
    }

    public void writeReview() {
        writeReviewButton.click();
    }

    public boolean isProductInStock() {
        try {
            return inStockLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isProductOutOfStock() {
        try {
            return outOfStockLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSpecifications() {
        return specifications.getText();
    }

    public boolean isProductImageDisplayed() {
        return productImage.isDisplayed();
    }

    public boolean isReviewsSectionVisible() {
        try {
            return reviewsSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void selectDropdownOption(WebElement dropdown, String value) {
        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);
        select.selectByValue(value);
    }

    public void addProductToCart(String color, String size, int quantity) {
        selectColor(color);
        selectSize(size);
        setQuantity(quantity);
        clickAddToCart();
    }
}
