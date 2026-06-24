package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import stepDefinitions.TestContext;
import utils.DriverManager;
import utils.ScreenshotUtil;

public class Hooks {

    private static final Logger LOG = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        LOG.info("===== START SCENARIO: {} =====", scenario.getName());
        // Touching TestContext here forces the WebDriver + page objects
        // to be created fresh at the start of every scenario.
        TestContext.getInstance();
    }

    @AfterStep
    public void afterEachStep(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((org.openqa.selenium.TakesScreenshot)
                    TestContext.getInstance().driver)
                    .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            ScreenshotUtil.capture(TestContext.getInstance().driver, scenario.getName());
            LOG.error(">> SCENARIO FAILED: {}", scenario.getName());
        } else {
            LOG.info(">> SCENARIO PASSED: {}", scenario.getName());
        }
        DriverManager.quitDriver();
        TestContext.reset();
        LOG.info("===== END SCENARIO: {} =====", scenario.getName());
    }
}
