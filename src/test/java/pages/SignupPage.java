package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {
    private final By accountInfoHeader = By.xpath("//b[text()='Enter Account Information']");
    private final By titleMrRadio = By.id("id_gender1");
    private final By passwordField = By.cssSelector("input[data-qa='password']");
    private final By dayDropdown = By.cssSelector("select[data-qa='days']");
    private final By monthDropdown = By.cssSelector("select[data-qa='months']");
    private final By yearDropdown = By.cssSelector("select[data-qa='years']");
    private final By firstNameField = By.cssSelector("input[data-qa='first_name']");
    private final By lastNameField = By.cssSelector("input[data-qa='last_name']");
    private final By companyField = By.cssSelector("input[data-qa='company']");
    private final By addressField = By.cssSelector("input[data-qa='address']");
    private final By address2Field = By.cssSelector("input[data-qa='address2']");
    private final By countryDropdown = By.cssSelector("select[data-qa='country']");
    private final By stateField = By.cssSelector("input[data-qa='state']");
    private final By cityField = By.cssSelector("input[data-qa='city']");
    private final By zipcodeField = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumberField = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    private final By accountCreatedMessage = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");
    private final By loggedInAsMessage = By.xpath("//a[contains(.,'Logged in as')]");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSignupDetailsPageVisible() {
        return isVisible(accountInfoHeader);
    }

    public void completeSignupForm(String password, String firstName, String lastName, String company,
                                   String address, String address2, String country, String state,
                                   String city, String zipcode, String mobileNumber) {
        click(titleMrRadio);
        type(passwordField, password);

        selectByVisibleText(dayDropdown, "10");
        selectByVisibleText(monthDropdown, "May");
        selectByVisibleText(yearDropdown, "1995");

        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(companyField, company);
        type(addressField, address);
        type(address2Field, address2);
        selectByVisibleText(countryDropdown, country);
        type(stateField, state);
        type(cityField, city);
        type(zipcodeField, zipcode);
        type(mobileNumberField, mobileNumber);

        click(createAccountButton);
    }

    public String getAccountCreatedMessage() {
        return getText(accountCreatedMessage);
    }

    public void clickContinueAfterAccountCreation() {
        click(continueButton);
    }

    public String getLoggedInAsMessage() {
        return getText(loggedInAsMessage);
    }
}

