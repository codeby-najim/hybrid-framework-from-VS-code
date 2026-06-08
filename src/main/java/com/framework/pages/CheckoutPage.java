package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage {
    private WebDriver driver;

    @FindBy(xpath = "//input[@id='firstName']")
    private WebElement firstNameField;

    @FindBy(xpath = "//input[@id='lastName']")
    private WebElement lastNameField;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='phone']")
    private WebElement phoneField;

    @FindBy(xpath = "//input[@id='address']")
    private WebElement addressField;

    @FindBy(xpath = "//input[@id='city']")
    private WebElement cityField;

    @FindBy(xpath = "//select[@id='state']")
    private WebElement stateDropdown;

    @FindBy(xpath = "//input[@id='postal-code']")
    private WebElement postalCodeField;

    @FindBy(xpath = "//textarea[@id='special-instructions']")
    private WebElement specialInstructionsField;

    @FindBy(xpath = "//input[@name='shipping-method']")
    private WebElement standardShippingRadio;

    @FindBy(xpath = "//input[@name='shipping-method'][@value='express']")
    private WebElement expressShippingRadio;

    @FindBy(xpath = "//input[@id='card-number']")
    private WebElement cardNumberField;

    @FindBy(xpath = "//input[@id='card-holder']")
    private WebElement cardHolderField;

    @FindBy(xpath = "//input[@id='expiry-date']")
    private WebElement expiryDateField;

    @FindBy(xpath = "//input[@id='cvv']")
    private WebElement cvvField;

    @FindBy(xpath = "//button[contains(text(), 'Place Order')]")
    private WebElement placeOrderButton;

    @FindBy(xpath = "//button[contains(text(), 'Back to Cart')]")
    private WebElement backToCartButton;

    @FindBy(xpath = "//div[@class='order-summary']")
    private WebElement orderSummary;

    @FindBy(xpath = "//span[@id='order-total']")
    private WebElement orderTotal;

    @FindBy(xpath = "//input[@id='terms-checkbox']")
    private WebElement termsCheckbox;

    @FindBy(xpath = "//span[@class='error-message']")
    private WebElement errorMessage;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPhone(String phone) {
        phoneField.clear();
        phoneField.sendKeys(phone);
    }

    public void enterAddress(String address) {
        addressField.clear();
        addressField.sendKeys(address);
    }

    public void enterCity(String city) {
        cityField.clear();
        cityField.sendKeys(city);
    }

    public void selectState(String state) {
        Select select = new Select(stateDropdown);
        select.selectByVisibleText(state);
    }

    public void enterPostalCode(String postalCode) {
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    public void enterSpecialInstructions(String instructions) {
        specialInstructionsField.clear();
        specialInstructionsField.sendKeys(instructions);
    }

    public void selectStandardShipping() {
        standardShippingRadio.click();
    }

    public void selectExpressShipping() {
        expressShippingRadio.click();
    }

    public void enterCardNumber(String cardNumber) {
        cardNumberField.clear();
        cardNumberField.sendKeys(cardNumber);
    }

    public void enterCardHolder(String cardHolder) {
        cardHolderField.clear();
        cardHolderField.sendKeys(cardHolder);
    }

    public void enterExpiryDate(String expiryDate) {
        expiryDateField.clear();
        expiryDateField.sendKeys(expiryDate);
    }

    public void enterCVV(String cvv) {
        cvvField.clear();
        cvvField.sendKeys(cvv);
    }

    public void acceptTermsAndConditions() {
        termsCheckbox.click();
    }

    public void placeOrder() {
        placeOrderButton.click();
    }

    public void backToCart() {
        backToCartButton.click();
    }

    public String getOrderTotal() {
        return orderTotal.getText();
    }

    public String getErrorMessage() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isOrderSummaryVisible() {
        try {
            return orderSummary.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillShippingDetails(String firstName, String lastName, String email, 
                                    String phone, String address, String city, 
                                    String state, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPhone(phone);
        enterAddress(address);
        enterCity(city);
        selectState(state);
        enterPostalCode(postalCode);
    }

    public void fillPaymentDetails(String cardNumber, String cardHolder, 
                                  String expiryDate, String cvv) {
        enterCardNumber(cardNumber);
        enterCardHolder(cardHolder);
        enterExpiryDate(expiryDate);
        enterCVV(cvv);
    }

    public boolean isPlaceOrderButtonEnabled() {
        return placeOrderButton.isEnabled();
    }
}