package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void validLoginShowsLoggedInMessage() {
        String email = ConfigReader.get("valid.login.email", "");
        String password = ConfigReader.get("valid.login.password", "");
        String expectedUserName = ConfigReader.get("valid.login.username", "");

        if (email.isBlank() || password.isBlank() || expectedUserName.isBlank()) {
            throw new SkipException("Set valid.login.email, valid.login.password, and valid.login.username in config or system properties.");
        }

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.clickSignupLogin();

        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form is not visible.");
        loginPage.loginWithValidCredentials(email, password);

        String loggedInMessage = loginPage.getLoggedInAsMessage();
        Assert.assertTrue(loggedInMessage.contains(expectedUserName),
                "Logged-in assertion message mismatch. Actual: " + loggedInMessage);
        Assert.assertTrue(loginPage.isLogoutVisible(), "Logout link is not visible after successful login.");
    }

    @Test(groups = {"regression"})
    public void invalidLoginShowsErrorMessage() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.clickSignupLogin();

        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form is not visible.");
        String error = loginPage.loginWithInvalidCredentials("invalid.user@example.com", "wrong-password");

        Assert.assertTrue(error.toLowerCase().contains("incorrect"), "Expected invalid login error was not shown.");
    }
}

