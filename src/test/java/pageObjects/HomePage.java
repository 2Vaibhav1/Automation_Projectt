package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.WaitUtils;

/**
 * Represents the Login screen of SauceDemo.
 * Named HomePage to match the requested project structure
 * (this is the first/home screen a user lands on).
 */
public class HomePage {

    private final WebDriver driver;

    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON   = By.id("login-button");
    private static final By ERROR_MESSAGE  = By.cssSelector("[data-test='error']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(ConfigReader.get("base.url"));
        WaitUtils.waitForVisible(driver, USERNAME_INPUT);
    }

    public void enterUsername(String username) {
        WaitUtils.waitForVisible(driver, USERNAME_INPUT).clear();
        driver.findElement(USERNAME_INPUT).sendKeys(username);
    }

    public void enterPassword(String password) {
        WaitUtils.waitForVisible(driver, PASSWORD_INPUT).clear();
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
    }

    public void clickLogin() {
        WaitUtils.waitForClickable(driver, LOGIN_BUTTON).click();
        WaitUtils.waitForPageLoad(driver);
    }

    public void login(String username, String password) {
        open();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isLoginPageDisplayed() {
        return WaitUtils.isPresent(driver, USERNAME_INPUT)
                && WaitUtils.isPresent(driver, LOGIN_BUTTON);
    }

    public String getErrorMessage() {
        return WaitUtils.isPresent(driver, ERROR_MESSAGE)
                ? WaitUtils.getText(driver, ERROR_MESSAGE) : "";
    }
}
