package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class WishlistPage {
    private WebDriver driver;

    @FindBy(css = "div[class*='wishlist-item']")
    private List<WebElement> wishlistItems;

    @FindBy(xpath = "//span[@class='item-title']")
    private List<WebElement> itemTitles;

    @FindBy(xpath = "//span[@class='item-price']")
    private List<WebElement> itemPrices;

    @FindBy(xpath = "//button[@class='remove-from-wishlist']")
    private List<WebElement> removeButtons;

    @FindBy(xpath = "//button[@class='add-to-cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(xpath = "//button[contains(text(), 'Share Wishlist')]")
    private WebElement shareWishlistButton;

    @FindBy(xpath = "//button[contains(text(), 'Print Wishlist')]")
    private WebElement printWishlistButton;

    @FindBy(xpath = "//div[@class='empty-wishlist-message']")
    private WebElement emptyWishlistMessage;

    @FindBy(xpath = "//h1[contains(text(), 'My Wishlist')]")
    private WebElement wishlistHeader;

    @FindBy(xpath = "//a[contains(text(), 'Continue Shopping')]")
    private WebElement continueShoppingLink;

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getWishlistItemCount() {
        return wishlistItems.size();
    }

    public void removeItemFromWishlist(int itemIndex) {
        if (itemIndex < removeButtons.size()) {
            removeButtons.get(itemIndex).click();
        }
    }

    public void addItemToCart(int itemIndex) {
        if (itemIndex < addToCartButtons.size()) {
            addToCartButtons.get(itemIndex).click();
        }
    }

    public void shareWishlist() {
        shareWishlistButton.click();
    }

    public void printWishlist() {
        printWishlistButton.click();
    }

    public void continueShopping() {
        continueShoppingLink.click();
    }

    public boolean isWishlistEmpty() {
        return wishlistItems.size() == 0;
    }

    public boolean isEmptyWishlistMessageVisible() {
        try {
            return emptyWishlistMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getItemTitle(int itemIndex) {
        if (itemIndex < itemTitles.size()) {
            return itemTitles.get(itemIndex).getText();
        }
        return "";
    }

    public String getItemPrice(int itemIndex) {
        if (itemIndex < itemPrices.size()) {
            return itemPrices.get(itemIndex).getText();
        }
        return "";
    }

    public boolean isWishlistHeaderVisible() {
        try {
            return wishlistHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getAllItemTitles() {
        List<String> titles = new java.util.ArrayList<>();
        for (WebElement title : itemTitles) {
            titles.add(title.getText());
        }
        return titles;
    }
}
