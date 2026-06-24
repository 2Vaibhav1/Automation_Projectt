package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

/**
 * Represents the Products listing screen of SauceDemo.
 * Named HostelPage to match the requested project structure
 * (this is the "browse/listing" screen, equivalent to a hostel listing page).
 */
public class HostelPage {

    private final WebDriver driver;

    private static final By PAGE_TITLE     = By.cssSelector(".title");
    private static final By SORT_DROPDOWN  = By.cssSelector("[data-test='product-sort-container']");
    private static final By PRODUCT_NAMES  = By.cssSelector(".inventory_item_name");
    private static final By PRODUCT_PRICES = By.cssSelector(".inventory_item_price");
    private static final By PRODUCT_CARDS  = By.cssSelector(".inventory_item");
    private static final By CART_ICON      = By.cssSelector(".shopping_cart_link");
    private static final By CART_BADGE     = By.cssSelector(".shopping_cart_badge");

    public HostelPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isPageDisplayed() {
        WaitUtils.waitForPageLoad(driver);
        return WaitUtils.isPresent(driver, PAGE_TITLE)
                && WaitUtils.getText(driver, PAGE_TITLE).equalsIgnoreCase("Products");
    }

    public int getProductCount() {
        return driver.findElements(PRODUCT_CARDS).size();
    }

    public List<String> getProductNames() {
        return WaitUtils.waitForAllVisible(driver, PRODUCT_NAMES).stream()
                .map(WebElement::getText).toList();
    }

    public List<String> getProductPrices() {
        return WaitUtils.waitForAllVisible(driver, PRODUCT_PRICES).stream()
                .map(WebElement::getText).toList();
    }

    public void sortProducts(String option) {
        WebElement dropdown = WaitUtils.waitForVisible(driver, SORT_DROPDOWN);
        Select select = new Select(dropdown);
        switch (option.toLowerCase()) {
            case "az"   -> select.selectByValue("az");
            case "za"   -> select.selectByValue("za");
            case "lohi" -> select.selectByValue("lohi");
            case "hilo" -> select.selectByValue("hilo");
            default     -> select.selectByValue("az");
        }
        WaitUtils.waitForPageLoad(driver);
        pause(1500); // wait for re-render after sort
    }

    /**
     * Finds the product card by name and clicks its Add to Cart button.
     * Uses JavaScript click as a fallback to handle any overlay issues.
     */
    public void addProductToCartByName(String productName) {
        List<WebElement> cards = driver.findElements(PRODUCT_CARDS);
        for (WebElement card : cards) {
            String name = card.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
            if (name.equalsIgnoreCase(productName)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView({block:'center'});", card);
                pause(500);

                WebElement btn = card.findElement(By.cssSelector("button[data-test^='add-to-cart']"));
                js.executeScript("arguments[0].click();", btn);

                try {
                    new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(d -> !d.findElements(CART_BADGE).isEmpty());
                } catch (Exception e) {
                    // continue even if badge wait times out
                }

                pause(800);
                return;
            }
        }
        throw new RuntimeException("Product not found on inventory page: " + productName);
    }

    public int getCartBadgeCount() {
        pause(500);
        if (!WaitUtils.isPresent(driver, CART_BADGE)) return 0;
        try {
            return Integer.parseInt(WaitUtils.getText(driver, CART_BADGE).trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void clickCartIcon() {
        WaitUtils.waitForClickable(driver, CART_ICON).click();
        WaitUtils.waitForPageLoad(driver);
        pause(1000);
    }

    private void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
