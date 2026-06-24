package stepDefinitions;

import org.openqa.selenium.WebDriver;
import pageObjects.BookingPage;
import pageObjects.HomePage;
import pageObjects.HostelPage;
import utils.DriverManager;

/**
 * Holds shared WebDriver and Page Object instances so that
 * separate step-definition classes (SearchSteps, FilterSteps,
 * BookingSteps) can all act on the same browser session within
 * one scenario.
 */
public class TestContext {

    private static TestContext instance;

    public final WebDriver driver;
    public final HomePage homePage;
    public final HostelPage hostelPage;
    public final BookingPage bookingPage;

    private TestContext() {
        this.driver = DriverManager.getDriver();
        this.homePage = new HomePage(driver);
        this.hostelPage = new HostelPage(driver);
        this.bookingPage = new BookingPage(driver);
    }

    public static TestContext getInstance() {
        if (instance == null) {
            instance = new TestContext();
        }
        return instance;
    }

    public static void reset() {
        instance = null;
    }
}
