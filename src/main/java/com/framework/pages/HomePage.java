package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;

    @FindBy(id = "search")
    private WebElement searchBox;

    @FindBy(id = "cart")
    private WebElement cartIcon;

    @FindBy(linkText = "Products")
    private WebElement productsLink;

    @FindBy(linkText = "Checkout")
    private WebElement checkoutLink;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchForProduct(String productName) {
        searchBox.sendKeys(productName);
        searchBox.submit();
    }

    public void navigateToCart() {
        cartIcon.click();
    }

    public void navigateToProducts() {
        productsLink.click();
    }

    public void navigateToCheckout() {
        checkoutLink.click();
    }
}