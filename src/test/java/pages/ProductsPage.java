package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {
    private final By productsHeader = By.cssSelector("h2.title.text-center");
    private final By firstProductName = By.xpath("(//div[contains(@class,'productinfo')]//p)[1]");
    private final By firstProductAddToCartButton = By.xpath("(//a[contains(@class,'add-to-cart') and @data-product-id])[1]");
    private final By viewCartLinkInModal = By.xpath("//u[text()='View Cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductsPageVisible() {
        return isVisible(productsHeader);
    }

    public String getFirstProductName() {
        return getText(firstProductName);
    }

    public void addFirstProductToCart() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(firstProductAddToCartButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public CartPage clickViewCartFromModal() {
        click(viewCartLinkInModal);
        return new CartPage(driver);
    }
}



