package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

public class HomePage extends BasePage {
    private final By homeLink = By.cssSelector("a[href='/']");
    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By productsLink = By.cssSelector("a[href='/products']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageLoaded() {
        return waitForVisible(homeLink).isDisplayed() && waitForVisible(signupLoginLink).isDisplayed();
    }

    public LoginPage clickSignupLogin() {
        try {
            click(signupLoginLink);
        } catch (TimeoutException timeoutException) {
            String baseUrl = ConfigReader.get("base.url", "https://automationexercise.com/");
            String normalizedBaseUrl = baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";
            driver.get(normalizedBaseUrl + "login");
        }
        return new LoginPage(driver);
    }

    public ProductsPage clickProducts() {
        click(productsLink);
        return new ProductsPage(driver);
    }
}

