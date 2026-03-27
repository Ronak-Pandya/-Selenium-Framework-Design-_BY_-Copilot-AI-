package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    private final By cartRows = By.cssSelector("#cart_info_table tbody tr");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasAnyProduct() {
        return !driver.findElements(cartRows).isEmpty();
    }

    public boolean isProductInCart(String productName) {
        By productInCart = By.xpath(
                "//td[@class='cart_description']//a[contains(normalize-space(),\""
                        + productName + "\")]"
        );
        return isVisible(productInCart);
    }
}


