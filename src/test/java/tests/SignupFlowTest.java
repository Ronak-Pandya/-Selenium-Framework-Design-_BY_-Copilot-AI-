package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductsPage;
import pages.SignupPage;

import java.util.UUID;

public class SignupFlowTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void userCanSignupAndLoginSuccessfully() {
        String uniqueId = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String userName = "qauser" + uniqueId;
        String email = userName + "@mailinator.com";
        String password = "Pass@12345";

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.clickSignupLogin();

        SignupPage signupPage = loginPage.startSignup(userName, email);
        Assert.assertTrue(signupPage.isSignupDetailsPageVisible(), "Signup details page is not visible.");

        signupPage.completeSignupForm(
                password,
                "QA",
                "User",
                "Copilot QA",
                "Street 123",
                "Area Block",
                "India",
                "Gujarat",
                "Ahmedabad",
                "380001",
                "9999999999"
        );

        String accountCreatedMessage = signupPage.getAccountCreatedMessage();
        Assert.assertTrue(accountCreatedMessage.toUpperCase().contains("ACCOUNT CREATED"),
                "Account creation message not found. Actual: " + accountCreatedMessage);

        signupPage.clickContinueAfterAccountCreation();
        Assert.assertTrue(signupPage.getLoggedInAsMessage().contains(userName),
                "Logged-in message did not contain created username.");

        loginPage.clickLogout();
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form is not visible after logout.");

        loginPage.loginWithValidCredentials(email, password);
        Assert.assertTrue(loginPage.getLoggedInAsMessage().contains(userName),
                "Successful login message assertion failed after signup.");

        homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProducts();
        Assert.assertTrue(productsPage.isProductsPageVisible(), "Products page is not visible.");

        String expectedProductName = productsPage.getFirstProductName();
        productsPage.addFirstProductToCart();

        CartPage cartPage = productsPage.clickViewCartFromModal();
        Assert.assertTrue(cartPage.hasAnyProduct(), "No product is present in the cart.");
        Assert.assertTrue(cartPage.isProductInCart(expectedProductName),
                "Expected product was not found in the cart: " + expectedProductName);
    }
}

