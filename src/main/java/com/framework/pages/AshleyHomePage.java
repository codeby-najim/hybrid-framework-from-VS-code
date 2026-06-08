package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Ashley Furniture Homepage
 * This page object represents the main landing page of Ashley Furniture website.
 * Handles navigation, search, and homepage interactions.
 */
public class AshleyHomePage {
    private WebDriver driver;
    private Actions actions;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://www.ashleyfurniture.com/";

    @FindBy(xpath = "//input[@placeholder='Search our site']")
    private WebElement searchBox;

    @FindBy(xpath = "//button[contains(@aria-label, 'Search')]")
    private WebElement searchButton;

    @FindBy(xpath = "//a[contains(text(), 'Living Room')]")
    private WebElement livingRoomLink;

    @FindBy(xpath = "//a[contains(text(), 'Bedroom')]")
    private WebElement bedroomLink;

    @FindBy(xpath = "//a[contains(text(), 'Dining')]")
    private WebElement diningLink;

    @FindBy(xpath = "//a[contains(text(), 'Sofas')]")
    private WebElement sofasLink;

    @FindBy(xpath = "//a[contains(text(), 'Sectionals')]")
    private WebElement sectionalsLink;

    @FindBy(xpath = "//a[contains(text(), 'Sale')]")
    private WebElement saleLink;

    @FindBy(xpath = "//a[contains(text(), 'Clearance')]")
    private WebElement clearanceLink;

    @FindBy(css = "button[class*='cart']")
    private WebElement cartIcon;

    @FindBy(css = "[aria-label*='Wishlist']")
    private WebElement wishlistIcon;

    @FindBy(xpath = "//span[@class='cart-count']")
    private WebElement cartCount;

    @FindBy(css = "div[class*='hero-banner']")
    private WebElement heroBanner;

    @FindBy(xpath = "//input[@placeholder='Enter your email']")
    private WebElement newsletterEmail;

    @FindBy(xpath = "//button[contains(text(), 'Subscribe')]")
    private WebElement subscribeButton;

    @FindBy(xpath = "//a[contains(text(), 'Store Locator')]")
    private WebElement storeLocatorLink;

    @FindBy(xpath = "//a[contains(text(), 'Help & Support')]")
    private WebElement helpSupportLink;

    @FindBy(xpath = "//a[contains(text(), 'About Us')]")
    private WebElement aboutUsLink;

    public AshleyHomePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to Ashley Furniture homepage
     */
    public void navigateToHomePage() {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.visibilityOf(heroBanner));
    }

    /**
     * Search for a product
     */
    public void searchProduct(String productName) {
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchButton.click();
        wait.until(ExpectedConditions.urlContains("search"));
    }

    /**
     * Navigate to categories
     */
    public void clickLivingRoomCategory() {
        actions.moveToElement(livingRoomLink).click().build().perform();
        wait.until(ExpectedConditions.urlContains("living"));
    }

    public void clickBedroomCategory() {
        actions.moveToElement(bedroomLink).click().build().perform();
        wait.until(ExpectedConditions.urlContains("bedroom"));
    }

    public void clickDiningCategory() {
        diningLink.click();
        wait.until(ExpectedConditions.urlContains("dining"));
    }

    public void clickSofasCategory() {
        sofasLink.click();
        wait.until(ExpectedConditions.urlContains("sofas"));
    }

    public void clickSectionalsCategory() {
        sectionalsLink.click();
        wait.until(ExpectedConditions.urlContains("sectionals"));
    }

    public void clickSaleSection() {
        saleLink.click();
        wait.until(ExpectedConditions.urlContains("sale"));
    }

    public void clickClearanceSection() {
        clearanceLink.click();
        wait.until(ExpectedConditions.urlContains("clearance"));
    }

    /**
     * Cart operations
     */
    public void clickCart() {
        cartIcon.click();
        wait.until(ExpectedConditions.urlContains("cart"));
    }

    public String getCartItemCount() {
        try {
            return cartCount.getText();
        } catch (Exception e) {
            return "0";
        }
    }

    /**
     * Wishlist operations
     */
    public void clickWishlist() {
        wishlistIcon.click();
        wait.until(ExpectedConditions.urlContains("wishlist"));
    }

    /**
     * Newsletter subscription
     */
    public void subscribeToNewsletter(String email) {
        newsletterEmail.sendKeys(email);
        subscribeButton.click();
        wait.until(ExpectedConditions.textToBePresentInElement(
            subscribeButton, "Thank you"));
    }

    /**
     * Footer navigation
     */
    public void clickStoreLocator() {
        storeLocatorLink.click();
        wait.until(ExpectedConditions.urlContains("store"));
    }

    public void clickHelpSupport() {
        helpSupportLink.click();
        wait.until(ExpectedConditions.urlContains("help"));
    }

    public void clickAboutUs() {
        aboutUsLink.click();
        wait.until(ExpectedConditions.urlContains("about"));
    }

    /**
     * Verification methods
     */
    public boolean isHomePageLoaded() {
        try {
            return heroBanner.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSearchBoxVisible() {
        try {
            return searchBox.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
