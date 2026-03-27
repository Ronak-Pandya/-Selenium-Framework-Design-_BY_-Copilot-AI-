package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utils.ConfigReader;
import utils.DriverFactory;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    private String baseUrl;

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser", "baseUrl"})
    public void setUp(@Optional("") String browserParameter, @Optional("") String baseUrlParameter) {
        String browser = resolveBrowser(browserParameter);
        baseUrl = resolveBaseUrl(baseUrlParameter);

        DriverFactory.createDriver(browser);
        driver = DriverFactory.getDriver();

        int explicitWait = ConfigReader.getInt("explicit.wait.seconds", 15);
        int pageLoadTimeout = ConfigReader.getInt("page.load.timeout.seconds", 30);

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected String getBaseUrl() {
        return baseUrl;
    }

    private String resolveBrowser(String browserParameter) {
        if (browserParameter != null && !browserParameter.isBlank()) {
            return browserParameter;
        }
        return ConfigReader.get("browser", "chrome");
    }

    private String resolveBaseUrl(String baseUrlParameter) {
        if (baseUrlParameter != null && !baseUrlParameter.isBlank()) {
            return baseUrlParameter;
        }
        return ConfigReader.get("baseUrl", ConfigReader.get("base.url", "https://automationexercise.com/"));
    }
}
