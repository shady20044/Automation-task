package Tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

@Test(groups = "login")
public class LoginTest extends BaseTest {

    // Test Data
    private final String VALID_USER = "standard_user";
    private final String VALID_PASSWORD = "secret_sauce";
    private final String INVALID_USER = "invalid_user";
    private final String INVALID_PASSWORD = "invalid_sauce";
    private final String LOCKED_USER = "locked_out_user";

    // Expected Messages
    private final String INVALID_CREDS_ERROR = "Epic sadface: Username and password do not match any user in this service";
    private final String LOCKED_OUT_ERROR = "Epic sadface: Sorry, this user has been locked out.";

    @Test(priority = 1, groups = {"smoke", "positive"})
    public void validLoginShowsProductsPage() {
        new LoginPage(driver).loginAs(VALID_USER, VALID_PASSWORD);

        // Verify successful navigation to inventory page
        wait.until(ExpectedConditions.urlContains("inventory"));
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "URL did not contain 'inventory'");
    }

    @Test(priority = 2, groups = {"negative", "regression"})
    public void invalidLoginShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(INVALID_USER, INVALID_PASSWORD);

        // Verify error message for non-existent credentials
        Assert.assertEquals(loginPage.getErrorMessage(), INVALID_CREDS_ERROR);
    }

    @Test(priority = 3, groups = {"negative", "regression"})
    public void lockedOutLoginShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(LOCKED_USER, VALID_PASSWORD);

        // Verify error message for locked user
        Assert.assertEquals(loginPage.getErrorMessage(), LOCKED_OUT_ERROR);
    }
}