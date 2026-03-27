package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By loginHeader = By.xpath("//h2[text()='Login to your account']");
    private final By emailField = By.cssSelector("input[data-qa='login-email']");
    private final By passwordField = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By errorMessage = By.cssSelector(".login-form form p");
    private final By loggedInAsMessage = By.xpath("//a[contains(.,'Logged in as')]");
    private final By logoutLink = By.cssSelector("a[href='/logout']");
    private final By signupNameField = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailField = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginFormVisible() {
        return waitForVisible(loginHeader).isDisplayed();
    }

    public String loginWithInvalidCredentials(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
        return getText(errorMessage);
    }

    public void loginWithValidCredentials(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    public String getLoggedInAsMessage() {
        return getText(loggedInAsMessage);
    }

    public boolean isLogoutVisible() {
        return waitForVisible(logoutLink).isDisplayed();
    }

    public SignupPage startSignup(String name, String email) {
        type(signupNameField, name);
        type(signupEmailField, email);
        click(signupButton);
        return new SignupPage(driver);
    }

    public void clickLogout() {
        click(logoutLink);
    }
}
