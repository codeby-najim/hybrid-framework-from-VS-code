package com.framework.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.framework.base.BaseTest;
import com.framework.pages.LoginPage;

public class LoginTests extends BaseTest {
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void testValidLogin() {
        loginPage.enterUsername("validUser");
        loginPage.enterPassword("validPassword");
        loginPage.submitLogin();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login was not successful for valid credentials.");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        loginPage.enterUsername("invalidUser");
        loginPage.enterPassword("invalidPassword");
        loginPage.submitLogin();
        Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Error message was not displayed for invalid credentials.");
    }

    @Test(priority = 3)
    public void testEmptyUsername() {
        loginPage.enterUsername("");
        loginPage.enterPassword("somePassword");
        loginPage.submitLogin();
        Assert.assertTrue(loginPage.isUsernameErrorDisplayed(), "Username error message was not displayed.");
    }

    @Test(priority = 4)
    public void testEmptyPassword() {
        loginPage.enterUsername("someUser");
        loginPage.enterPassword("");
        loginPage.submitLogin();
        Assert.assertTrue(loginPage.isPasswordErrorDisplayed(), "Password error message was not displayed.");
    }

    @Test(priority = 5)
    public void testLogout() {
        loginPage.enterUsername("validUser");
        loginPage.enterPassword("validPassword");
        loginPage.submitLogin();
        loginPage.logout();
        Assert.assertTrue(loginPage.isLogoutSuccessful(), "Logout was not successful.");
    }

    @Test(priority = 6)
    public void testRememberMeFunctionality() {
        loginPage.enterUsername("validUser");
        loginPage.enterPassword("validPassword");
        loginPage.checkRememberMe();
        loginPage.submitLogin();
        // Simulate closing and reopening the browser
        driver.quit();
        setUp(); // Reinitialize the driver
        loginPage.navigateToLoginPage();
        Assert.assertTrue(loginPage.isUsernamePreFilled("validUser"), "Username was not remembered.");
    }

    @Test(priority = 7)
    public void testPasswordVisibilityToggle() {
        loginPage.enterPassword("validPassword");
        Assert.assertTrue(loginPage.isPasswordVisible(), "Password should be visible after clicking the toggle.");
        loginPage.togglePasswordVisibility();
        Assert.assertFalse(loginPage.isPasswordVisible(), "Password should be hidden after clicking the toggle again.");
    }

    @Test(priority = 8)
    public void testLoginWithSpecialCharacters() {
        loginPage.enterUsername("user!@#");
        loginPage.enterPassword("pass$%^");
        loginPage.submitLogin();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login was not successful with special characters.");
    }

    @Test(priority = 9)
    public void testLoginWithLongCredentials() {
        loginPage.enterUsername("aVeryLongUsernameThatExceedsNormalLength");
        loginPage.enterPassword("aVeryLongPasswordThatExceedsNormalLength");
        loginPage.submitLogin();
        Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Error message was not displayed for long credentials.");
    }

    @Test(priority = 10)
    public void testLoginPageElements() {
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), "Username field is not displayed.");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field is not displayed.");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button is not displayed.");
    }
}