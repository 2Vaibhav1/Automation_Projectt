package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

/**
 * Represents the Cart + Checkout + Confirmation flow of SauceDemo.
 * Named BookingPage to match the requested project structure
 * (equivalent to the "booking" / order-completion flow).
 */
public class BookingPage {

    private final WebDriver driver;

    // ── Cart ──────────────────────────────────────────────────────────────
    private static final By CART_TITLE      = By.cssSelector(".title");
    private static final By ITEM_NAME       = By.cssSelector(".inventory_item_name");
    private static final By ITEM_PRICE      = By.cssSelector(".inventory_item_price");
    private static final By CHECKOUT_BUTTON = By.id("checkout");

    // ── Checkout Step 1 ───────────────────────────────────────────────────
    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME  = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE_BTN = By.id("continue");

    // ── Checkout Step 2 ───────────────────────────────────────────────────
    private static final By FINISH_BTN    = By.id("finish");
    private static final By SUMMARY_TOTAL = By.cssSelector(".summary_total_label");
    private static final By ITEM_TOTAL    = By.cssSelector(".summary_subtotal_label");
    private static final By TAX_LABEL     = By.cssSelector(".summary_tax_label");

    // ── Checkout Step 3 (Confirmation) ───────────────────────────────────
    private static final By CONFIRM_HEADER = By.cssSelector(".complete-header");
    private static final By CONFIRM_TEXT   = By.cssSelector(".complete-text");
    private static final By BACK_HOME_BTN  = By.id("back-to-products");

    public BookingPage(WebDriver driver) {
        this.driver = driver;
    }

    // ── Cart methods ──────────────────────────────────────────────────────

    public boolean isCartPageDisplayed() {
        WaitUtils.waitForPageLoad(driver);
        return WaitUtils.isPresent(driver, CART_TITLE)
                && WaitUtils.getText(driver, CART_TITLE).equalsIgnoreCase("Your Cart");
    }

    public boolean isProductInCart(String productName) {
        return driver.findElements(ITEM_NAME).stream()
                .anyMatch(el -> el.getText().trim().equalsIgnoreCase(productName));
    }

    public String getFirstItemName() {
        List<WebElement> names = driver.findElements(ITEM_NAME);
        return names.isEmpty() ? "" : names.get(0).getText().trim();
    }

    public String getFirstItemPrice() {
        List<WebElement> prices = driver.findElements(ITEM_PRICE);
        return prices.isEmpty() ? "" : prices.get(0).getText().trim();
    }

    public void clickCheckout() {
        WaitUtils.waitForClickable(driver, CHECKOUT_BUTTON).click();
        WaitUtils.waitForPageLoad(driver);
    }

    // ── Checkout Step 1 ───────────────────────────────────────────────────

    public boolean isStep1Displayed() {
        return driver.getCurrentUrl().contains("checkout-step-one");
    }

    public void fillInfoAndContinue(String firstName, String lastName, String zip) {
        WaitUtils.waitForVisible(driver, FIRST_NAME).sendKeys(firstName);
        driver.findElement(LAST_NAME).sendKeys(lastName);
        driver.findElement(POSTAL_CODE).sendKeys(zip);
        WaitUtils.waitForClickable(driver, CONTINUE_BTN).click();
        WaitUtils.waitForPageLoad(driver);
    }

    // ── Checkout Step 2 ───────────────────────────────────────────────────

    public boolean isStep2Displayed() {
        return driver.getCurrentUrl().contains("checkout-step-two");
    }

    public String getItemTotal() {
        return WaitUtils.isPresent(driver, ITEM_TOTAL) ? WaitUtils.getText(driver, ITEM_TOTAL) : "";
    }

    public String getTax() {
        return WaitUtils.isPresent(driver, TAX_LABEL) ? WaitUtils.getText(driver, TAX_LABEL) : "";
    }

    public String getOrderTotal() {
        return WaitUtils.isPresent(driver, SUMMARY_TOTAL) ? WaitUtils.getText(driver, SUMMARY_TOTAL) : "";
    }

    public void clickFinish() {
        WaitUtils.waitForClickable(driver, FINISH_BTN).click();
        WaitUtils.waitForPageLoad(driver);
    }

    // ── Checkout Step 3 (Confirmation) ───────────────────────────────────

    public boolean isOrderConfirmed() {
        if (!WaitUtils.isPresent(driver, CONFIRM_HEADER)) return false;
        return WaitUtils.getText(driver, CONFIRM_HEADER).toLowerCase().contains("thank you");
    }

    public String getConfirmationHeader() {
        return WaitUtils.isPresent(driver, CONFIRM_HEADER) ? WaitUtils.getText(driver, CONFIRM_HEADER) : "";
    }

    public String getConfirmationText() {
        return WaitUtils.isPresent(driver, CONFIRM_TEXT) ? WaitUtils.getText(driver, CONFIRM_TEXT) : "";
    }

    public void clickBackHome() {
        WaitUtils.waitForClickable(driver, BACK_HOME_BTN).click();
        WaitUtils.waitForPageLoad(driver);
    }
}
