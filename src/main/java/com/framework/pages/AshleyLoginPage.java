package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AshleyLoginPage {
    private WebDriver driver;

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[contains(text(), 'Sign In')]")
    private WebElement signInButton;

    @FindBy(xpath = "//a[contains(text(), 'Create Account')]")
    private WebElement createAccountLink;

    @FindBy(xpath = "//a[contains(text(), 'Forgot Password')]")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//input[@id='remember-me']")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//div[@class='error-message']")
    private WebElement errorMessage;

    @FindBy(xpath = "//h1[contains(text(), 'Sign In')]")
    private WebElement signInHeader;

    @FindBy(xpath = "//a[contains(text(), 'Continue as Guest')]")
    private WebElement continueAsGuestLink;

    @FindBy(xpath = "//input[@id='google-signin']")
    private WebElement googleSigninButton;

    @FindBy(xpath = "//input[@id='facebook-signin']")
    private WebElement facebookSigninButton;

    @FindBy(xpath = "//span[@class='success-message']")
    private WebElement successMessage;

    public AshleyLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        driver.get("https://store.ashleyfurniture.in/pages/login");
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickSignIn() {
        signInButton.click();
    }

    public void clickRememberMe() {
        rememberMeCheckbox.click();
    }

    public void clickCreateAccount() {
        createAccountLink.click();
    }

    public void clickForgotPassword() {
        forgotPasswordLink.click();
    }

    public void clickContinueAsGuest() {
        continueAsGuestLink.click();
    }

    public void clickGoogleSignin() {
        googleSigninButton.click();
    }

    public void clickFacebookSignin() {
        facebookSigninButton.click();
    }

    public String getErrorMessage() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getSuccessMessage() {
        try {
            return successMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isSignInPageLoaded() {
        try {
            return signInHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void loginUser(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
    }

    public void loginUserWithRememberMe(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickRememberMe();
        clickSignIn();
    }
}
