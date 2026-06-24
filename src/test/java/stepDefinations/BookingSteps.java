package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BookingSteps {

    private final TestContext context = TestContext.getInstance();

    @When("the user adds {string} to the cart")
    public void the_user_adds_product_to_cart(String productName) {
        context.hostelPage.addProductToCartByName(productName);
    }

    @Then("the cart badge should show {int} item")
    public void the_cart_badge_should_show_item(int expectedCount) {
        int actual = context.hostelPage.getCartBadgeCount();
        Assert.assertEquals(actual, expectedCount,
                "Cart badge count did not match expected value");
    }

    @When("the user opens the cart")
    public void the_user_opens_the_cart() {
        context.hostelPage.clickCartIcon();
    }

    @Then("the cart page should display {string}")
    public void the_cart_page_should_display(String productName) {
        Assert.assertTrue(context.bookingPage.isCartPageDisplayed(), "Cart page did not load");
        Assert.assertTrue(context.bookingPage.isProductInCart(productName),
                "'" + productName + "' not found in cart. Found: " + context.bookingPage.getFirstItemName());
    }

    @When("the user proceeds to checkout")
    public void the_user_proceeds_to_checkout() {
        context.bookingPage.clickCheckout();
        Assert.assertTrue(context.bookingPage.isStep1Displayed(), "Checkout step 1 did not load");
    }

    @And("the user fills in shipping details {string} {string} {string}")
    public void the_user_fills_in_shipping_details(String firstName, String lastName, String zip) {
        context.bookingPage.fillInfoAndContinue(firstName, lastName, zip);
        Assert.assertTrue(context.bookingPage.isStep2Displayed(), "Checkout step 2 did not load");
    }

    @Then("the order overview should display the item total, tax, and order total")
    public void the_order_overview_should_display_totals() {
        Assert.assertFalse(context.bookingPage.getItemTotal().isEmpty(), "Item total missing");
        Assert.assertFalse(context.bookingPage.getTax().isEmpty(), "Tax missing");
        Assert.assertFalse(context.bookingPage.getOrderTotal().isEmpty(), "Order total missing");
    }

    @When("the user finishes the order")
    public void the_user_finishes_the_order() {
        context.bookingPage.clickFinish();
    }

    @Then("the order confirmation message should be displayed")
    public void the_order_confirmation_message_should_be_displayed() {
        Assert.assertTrue(context.bookingPage.isOrderConfirmed(),
                "Order confirmation ('Thank you') was not shown");
    }

    @When("the user returns to the products page")
    public void the_user_returns_to_the_products_page() {
        context.bookingPage.clickBackHome();
    }
}
