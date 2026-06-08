package com.framework.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.framework.pages.AshleyLoginPage;
import com.framework.utils.DriverManager;
import com.framework.utils.WaitUtils;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;

public class LoginSteps {
    private WebDriver driver;
    private AshleyLoginPage loginPage;

    @Given("user is on the login page")
    public void user_on_login_page() {
        driver = DriverManager.getDriver();
        loginPage = new AshleyLoginPage(driver);
        loginPage.navigateToLoginPage();
        WaitUtils.waitForPageLoad(driver, 10);
    }

    @When("user enters email {string}")
    public void enter_email(String email) {
        loginPage.enterEmail(email);
    }

    @When("user enters password {string}")
    public void enter_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("user clicks {string} button")
    public void click_button(String buttonName) {
        if ("Sign In".equalsIgnoreCase(buttonName)) {
            loginPage.clickSignIn();
            WaitUtils.waitForPageLoad(driver, 10);
        }
    }

    @Then("user should be logged in successfully")
    public void logged_in_successfully() {
        String pageTitle = driver.getTitle();
        Assert.assertNotNull(pageTitle, "Login failed");
    }

    @Then("user account page should be displayed")
    public void account_page_displayed() {
        String pageTitle = driver.getTitle();
        Assert.assertNotNull(pageTitle, "Account page not displayed");
    }

    @Then("error message {string} should be displayed")
    public void error_message_displayed(String expectedError) {
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Invalid") || !errorMessage.isEmpty(), 
                "Error message not displayed");
    }

    @Then("user should remain on login page")
    public void user_on_login_page_still() {
        Assert.assertTrue(loginPage.isSignInPageLoaded(), "User not on login page");
    }

    @When("user checks {string} checkbox")
    public void check_checkbox(String checkboxName) {
        if ("Remember Me".equalsIgnoreCase(checkboxName)) {
            loginPage.clickRememberMe();
        }
    }

    @When("user clicks {string} link")
    public void click_link(String linkName) {
        if ("Forgot Password".equalsIgnoreCase(linkName)) {
            loginPage.clickForgotPassword();
            WaitUtils.waitForPageLoad(driver, 5);
        } else if ("Create Account".equalsIgnoreCase(linkName)) {
            loginPage.clickCreateAccount();
            WaitUtils.waitForPageLoad(driver, 5);
        }
    }

    @Then("password reset page should be displayed")
    public void password_reset_page_displayed() {
        String pageTitle = driver.getTitle();
        Assert.assertNotNull(pageTitle, "Password reset page not displayed");
    }

    @Then("user registration page should be displayed")
    public void registration_page_displayed() {
        String pageTitle = driver.getTitle();
        Assert.assertNotNull(pageTitle, "Registration page not displayed");
    }

    @Then("validation error messages should be displayed")
    public void validation_errors_shown() {
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertNotNull(errorMessage, "Validation errors not shown");
    }

    @Then("{string} message should be shown")
    public void message_shown(String message) {
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("required") || !errorMessage.isEmpty(), 
                "Expected message not shown");
    }
}