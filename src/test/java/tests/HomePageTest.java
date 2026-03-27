package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void homePageLoadsSuccessfully() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page did not load expected elements.");
        Assert.assertTrue(homePage.getPageTitle().contains("Automation Exercise"), "Unexpected page title.");
        Assert.assertTrue(driver.getCurrentUrl().startsWith(getBaseUrl()), "Unexpected URL loaded.");
    }
}

