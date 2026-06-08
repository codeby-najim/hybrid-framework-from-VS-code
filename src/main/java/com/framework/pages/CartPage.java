package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    @FindBy(css = "div[class*='cart-item']")
    private List<WebElement> cartItems;

    @FindBy(xpath = "//span[@class='item-quantity']")
    private List<WebElement> itemQuantities;

    @FindBy(xpath = "//span[@class='item-price']")
    private List<WebElement> itemPrices;

    @FindBy(xpath = "//button[@class='remove-item']")
    private List<WebElement> removeButtons;

    @FindBy(xpath = "//input[@class='quantity-input']")
    private List<WebElement> quantityInputs;

    @FindBy(xpath = "//span[@id='subtotal']")
    private WebElement subtotalAmount;

    @FindBy(xpath = "//span[@id='tax']")
    private WebElement taxAmount;

    @FindBy(xpath = "//span[@id='shipping']")
    private WebElement shippingAmount;

    @FindBy(xpath = "//span[@id='total']")
    private WebElement totalAmount;

    @FindBy(xpath = "//button[contains(text(), 'Proceed to Checkout')]")
    private WebElement proceedCheckoutButton;

    @FindBy(xpath = "//button[contains(text(), 'Continue Shopping')]")
    private WebElement continueShoppingButton;

    @FindBy(xpath = "//div[@class='empty-cart-message']")
    private WebElement emptyCartMessage;

    @FindBy(xpath = "//input[@id='coupon-code']")
    private WebElement couponCodeInput;

    @FindBy(xpath = "//button[contains(text(), 'Apply Coupon')]")
    private WebElement applyCouponButton;

    @FindBy(xpath = "//span[@class='discount-amount']")
    private WebElement discountAmount;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public void removeItemFromCart(int itemIndex) {
        if (itemIndex < removeButtons.size()) {
            removeButtons.get(itemIndex).click();
        }
    }

    public void updateItemQuantity(int itemIndex, int quantity) {
        if (itemIndex < quantityInputs.size()) {
            quantityInputs.get(itemIndex).clear();
            quantityInputs.get(itemIndex).sendKeys(String.valueOf(quantity));
        }
    }

    public String getSubtotal() {
        return subtotalAmount.getText();
    }

    public String getTax() {
        return taxAmount.getText();
    }

    public String getShipping() {
        return shippingAmount.getText();
    }

    public String getTotal() {
        return totalAmount.getText();
    }

    public void proceedToCheckout() {
        proceedCheckoutButton.click();
    }

    public void continueShopping() {
        continueShoppingButton.click();
    }

    public void applyCoupon(String couponCode) {
        couponCodeInput.sendKeys(couponCode);
        applyCouponButton.click();
    }

    public String getDiscountAmount() {
        try {
            return discountAmount.getText();
        } catch (Exception e) {
            return "No discount";
        }
    }

    public boolean isCartEmpty() {
        return cartItems.size() == 0;
    }

    public boolean isEmptyCartMessageVisible() {
        try {
            return emptyCartMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getItemPrice(int itemIndex) {
        if (itemIndex < itemPrices.size()) {
            return itemPrices.get(itemIndex).getText();
        }
        return "";
    }

    public String getItemQuantity(int itemIndex) {
        if (itemIndex < itemQuantities.size()) {
            return itemQuantities.get(itemIndex).getText();
        }
        return "";
    }

    public boolean isProceedCheckoutButtonEnabled() {
        return proceedCheckoutButton.isEnabled();
    }
}
