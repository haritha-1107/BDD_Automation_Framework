package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.JsonDataReader;

import java.util.List;
import java.util.stream.Collectors;

/**
 * This class contains step definitions for cart functionality
 */
public class CartSteps {

    private static final Logger log = LogManager.getLogger(CartSteps.class);

    private HomePage home = new HomePage(BaseTest.getDriver());
    private ProductPage productPage = new ProductPage(BaseTest.getDriver());
    private CartPage cart = new CartPage(BaseTest.getDriver());

    /**
     * Clicks on menu
     */
    @When("user clicks on the {string} menu")
    public void clickOnMenu(String key) {
        String menu = JsonDataReader.get(key);
        log.info("Clicking on menu: {}", menu);
        home.clickMenu(menu);
    }

    /**
     * Hovers on menu and selects submenu
     */
    @And("the user hovers on {string} sub menu item and selects {string}")
    public void hoverAndSelect(String menuKey, String subMenuKey) {
        String menu = JsonDataReader.get(menuKey);
        String subMenu = JsonDataReader.get(subMenuKey);
        log.info("Hovering on menu: {} and selecting submenu: {}", menu, subMenu);
        home.hoverAndSelectMenuItem(menu, subMenu);
    }

    /**
     * Selects product from results
     */
    @And("user selects {string} product from the displayed results")
    public void selectProduct(String key) {
        String product = JsonDataReader.get(key);
        log.info("Selecting product: {}", product);
        productPage.selectProductFromResults(product);
    }

    /**
     * Verifies page URL
     */
    @And("the page url should be {string}")
    public void verifyUrl(String key) {
        String expectedUrl = JsonDataReader.get(key);
        String actualUrl = home.geturl();

        log.info("Verifying URL. Expected contains: {}", expectedUrl);
        log.info("Actual URL: {}", actualUrl);

        Assert.assertTrue(actualUrl.contains(expectedUrl),
                "Expected URL: " + expectedUrl + " but got: " + actualUrl);
    }

    /**
     * Clicks on Add to Cart button
     */
    @When("user clicks on Add to cart")
    public void clickAddToCart() {
        log.info("Clicking on Add to Cart button");
        productPage.clickAddToCart();
    }

    /**
     * Navigates to cart page
     */
    @And("navigates to cart page")
    public void navigateToCart() {
        log.info("Navigating to cart page via cart icon");
        cart.clickCartIcon();
    }

    /**
     * Verifies products added to cart
     */
    @Then("the user will see products are added to the cart:")
    public void verifyCartItems(List<String> cartItems) {

        List<String> expectedItems = cartItems.stream()
                .map(JsonDataReader::get)
                .collect(Collectors.toList());

        List<String> actualItems = cart.getListOfCartItems();

        log.info("Expected cart items: {}", expectedItems);
        log.info("Actual cart items: {}", actualItems);

        Assert.assertEquals(actualItems, expectedItems,
                "Cart items do not match");
    }

    /**
     * Validates cart subtotal
     */
    @Then("user should see the subtotal in the cart page as {string}")
    public void validateSubTotal(String key) {
        double expected = Double.parseDouble(JsonDataReader.get(key));
        double actual = cart.getSubtotal();

        log.info("Validating subtotal. Expected: {}, Actual: {}", expected, actual);

        Assert.assertEquals(actual, expected, 0.01);
    }

    /**
     * Validates cart total
     */
    @Then("user should see expected cart total as {string}")
    public void validateTotal(String key) {
        double expected = Double.parseDouble(JsonDataReader.get(key));
        double actual = cart.getTotal();

        log.info("Validating total. Expected: {}, Actual: {}", expected, actual);

        Assert.assertEquals(actual, expected, 0.01);
    }

    /**
     * Validates cart item count
     */
    @And("user should see item count on cart icon as {string}")
    public void validateCartCount(String key) {
        String expected = JsonDataReader.get(key);
        String actual = cart.getCartCount();

        log.info("Validating cart count. Expected: {}, Actual: {}", expected, actual);

        Assert.assertEquals(actual, expected);
    }
}