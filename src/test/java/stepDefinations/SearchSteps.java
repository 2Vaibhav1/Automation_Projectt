package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utils.ConfigReader;

public class SearchSteps {

    private final TestContext context = TestContext.getInstance();

    @Given("the user is on the SauceDemo login page")
    public void the_user_is_on_the_login_page() {
        context.homePage.open();
        Assert.assertTrue(context.homePage.isLoginPageDisplayed(),
                "Login page did not load correctly");
    }

    @When("the user logs in with valid credentials")
    public void the_user_logs_in_with_valid_credentials() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        context.homePage.login(username, password);
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with(String username, String password) {
        context.homePage.login(username, password);
    }

    @Then("the products page should be displayed")
    public void the_products_page_should_be_displayed() {
        Assert.assertTrue(context.hostelPage.isPageDisplayed(),
                "Products page was not displayed after login");
    }

    @Then("at least one product should be listed")
    public void at_least_one_product_should_be_listed() {
        int count = context.hostelPage.getProductCount();
        Assert.assertTrue(count > 0, "No products found on the page");
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        String error = context.homePage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(), "Expected an error message but none was shown");
    }
}
