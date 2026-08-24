package Tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.List;

@Test(groups = "checkout")
public class ProductsTest extends BaseTest {

    // Test Data
    private final String USERNAME = "standard_user";
    private final String PASSWORD = "secret_sauce";
    private final String FIRST_NAME = "Shady";
    private final String LAST_NAME = "Mohamed";
    private final String POSTAL_CODE = "12345";
    private final int ITEM_COUNT = 3;

    // Expected Texts
    private final String EXPECTED_HEADER = "Thank you for your order!";
    private final String EXPECTED_TEXT = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";

    @Test(priority = 1, groups = {"smoke", "e2e"})
    public void completeCheckoutFlowWithDynamicProducts() {
        // Login
        new LoginPage(driver).loginAs(USERNAME, PASSWORD);
        wait.until(ExpectedConditions.urlContains("inventory"));

        // Select 3 items and verify Cart
        ProductsPage productsPage = new ProductsPage(driver);
        List<String> expectedItems = productsPage.addFirstNItems(ITEM_COUNT);

        productsPage.openCart();
        wait.until(ExpectedConditions.urlContains("cart"));
        Assert.assertEquals(productsPage.getCartItemNames(), expectedItems, "Cart item list does not match");

        // Checkout Step 1
        productsPage.clickCheckout();
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
        productsPage.enterCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);

        // Checkout Step 2
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));
        productsPage.clickFinish();

        // Verify Confirmation
        wait.until(ExpectedConditions.urlContains("checkout-complete"));
        Assert.assertEquals(productsPage.getCompleteHeader(), EXPECTED_HEADER, "Header mismatch");
        Assert.assertEquals(productsPage.getCompleteText(), EXPECTED_TEXT, "Text mismatch");
    }
}