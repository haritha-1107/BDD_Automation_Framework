package pages;

import org.openqa.selenium.*;
import utils.WaitUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * This class contains methods for CartPage
 */
public class CartPage {
    private WebDriver driver;
    private WaitUtil wait;

    /**
     * This is parameterized constructor for CartPage class
     */
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver);
    }

    private By cartIcon = By.cssSelector("[data-test='@web/CartLink']");
    private By cartCount = By.cssSelector("span[data-test='@web/CartLinkQuantity']");
    private By subtotalVal = By.cssSelector("span.styles_cart-summary-span__4h9y1");
    private By totalVal = By.cssSelector("[data-test='cart-order-summary'] div.styles_summary-heading__G1m7L");
    private By cartItemValues = By.cssSelector("a[data-test='cartItem-linked-title'] div[data-test='cartItem-title']");


    /**
     * Gets cart item count
     */
    public String getCartCount() {
        return driver.findElement(cartCount).getText();
    }
    /**
     * Gets cart subtotal value
     */
    public double getSubtotal() {
        return parsePrice(driver.findElement(subtotalVal).getText());
    }


    /**
     * Gets cart total value
     */
    public double getTotal() {
        return parsePrice(driver.findElement(totalVal).getText());
    }

    /**
     * Parses price value from text
     */
    private double parsePrice(String text) {
        Matcher matcher = Pattern.compile("\\d+\\.\\d{2}").matcher(text);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group());
        }
        throw new IllegalArgumentException("No valid price found in: " + text);
    }

    /**
     * retrieves a list of all items
     */
    public List<String> getListOfCartItems() {
        wait.waitForVisibility(subtotalVal);
        List<WebElement> elements = driver.findElements(cartItemValues);
        List<String> items = new ArrayList<>();
        for (WebElement el : elements) {
            items.add(el.getText().trim());
        }
        return items;
    }

    /**
     * Clicks on the cart icon to navigate to the cart page
     */
    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }
}