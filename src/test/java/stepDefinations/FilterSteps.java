package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utils.ConfigReader;

import java.util.Comparator;
import java.util.List;

public class FilterSteps {

    private final TestContext context = TestContext.getInstance();

    @Given("the user is logged in to SauceDemo")
    public void the_user_is_logged_in() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        context.homePage.login(username, password);
        Assert.assertTrue(context.hostelPage.isPageDisplayed(), "Login failed — products page not shown");
    }

    @When("the user sorts products by {string}")
    public void the_user_sorts_products_by(String option) {
        context.hostelPage.sortProducts(option);
    }

    @Then("the products should be displayed in ascending price order")
    public void products_should_be_in_ascending_price_order() {
        List<String> prices = context.hostelPage.getProductPrices();
        List<Double> values = prices.stream()
                .map(p -> Double.parseDouble(p.replace("$", "")))
                .toList();
        List<Double> sorted = values.stream().sorted().toList();
        Assert.assertEquals(values, sorted, "Products are not sorted by price ascending");
    }

    @Then("the products should be displayed in alphabetical order")
    public void products_should_be_in_alphabetical_order() {
        List<String> names = context.hostelPage.getProductNames();
        List<String> sorted = names.stream().sorted(Comparator.naturalOrder()).toList();
        Assert.assertEquals(names, sorted, "Products are not sorted alphabetically");
    }
}
