package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By inventoryItems = By.className("inventory_item");
    private final By itemName = By.className("inventory_item_name");
    private final By addToCartBtn = By.cssSelector("button[id^='add-to-cart']");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");

    private final By cartItemNames = By.className("inventory_item_name");
    private final By checkoutBtn = By.id("checkout");

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueBtn = By.id("continue");

    private final By finishBtn = By.id("finish");
    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<String> addFirstNItems(int count) {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        List<String> addedItemNames = new ArrayList<>();

        for (int i = 0; i < count && i < items.size(); i++) {
            WebElement item = items.get(i);
            addedItemNames.add(item.findElement(itemName).getText());
            item.findElement(addToCartBtn).click();
        }
        return addedItemNames;
    }

    public void openCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public List<String> getCartItemNames() {
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemNames));
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
    }

    public void enterCheckoutInformation(String firstName, String lastName, String postalCode) {
        WebElement first = wait.until(ExpectedConditions.elementToBeClickable(firstNameInput));
        first.click();
        first.sendKeys(firstName);

        WebElement last = wait.until(ExpectedConditions.elementToBeClickable(lastNameInput));
        last.click();
        last.sendKeys(lastName);

        WebElement zip = wait.until(ExpectedConditions.elementToBeClickable(postalCodeInput));
        zip.click();
        zip.sendKeys(postalCode);

        wait.until(ExpectedConditions.attributeToBeNotEmpty(zip, "value"));

        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
    }

    public String getCompleteHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader)).getText();
    }

    public String getCompleteText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeText)).getText();
    }
}