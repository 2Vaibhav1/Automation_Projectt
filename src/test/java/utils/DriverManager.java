package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            DRIVER.set(createDriver());
        }
        return DRIVER.get();
    }

    private static WebDriver createDriver() {
        String browser = ConfigReader.get("browser", "chrome").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless", false);

        WebDriver driver = switch (browser) {
            case "edge" -> createEdgeDriver(headless);
            default     -> createChromeDriver(headless);
        };

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getInt("implicit.wait", 0)));
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(ConfigReader.getInt("page.load.timeout", 30)));

        return driver;
    }

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--disable-notifications", "--no-sandbox",
                          "--disable-dev-shm-usage", "--disable-popup-blocking");
        if (headless) opts.addArguments("--headless=new", "--window-size=1920,1080");
        return new ChromeDriver(opts);
    }

    private static WebDriver createEdgeDriver(boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions opts = new EdgeOptions();
        opts.addArguments("--disable-notifications");
        if (headless) opts.addArguments("--headless=new", "--window-size=1920,1080");
        return new EdgeDriver(opts);
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            try {
                DRIVER.get().quit();
            } catch (Exception ignored) {
                // session may already be closed
            } finally {
                DRIVER.remove();
            }
        }
    }
}
