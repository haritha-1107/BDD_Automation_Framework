package pages;

import org.openqa.selenium.*;
import utils.WaitUtil;

import java.util.List;

/**
 * This class has methods for ProductPage
 */
public class ProductPage {

    private WebDriver driver;
    private WaitUtil wait;

    /**
     * Initializes ProductPage with driver and wait utilities
     */
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver);
    }

    private By addToCartBtn = By.cssSelector("button[data-test='shippingButton']");
    //private By productTitles = By.cssSelector("[data-test='@web/ProductCard/title']");

    /**
     * Selects a product from results based on product name
     */
    public void selectProductFromResults(String productName) {
        By locator = By.cssSelector("a[data-test*='ProductCard/title'] div[title]");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < 10; i++) {
            List<WebElement> products = driver.findElements(locator);
            for (WebElement product : products) {
                try {
                    String titleAttr = product.getAttribute("title");
                    if (titleAttr != null && titleAttr.contains(productName)) {
                        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", product);
                        product.click();
                        return;
                    }
                } catch (StaleElementReferenceException e) {
                    break;
                }
            }
            js.executeScript("window.scrollBy(0, 1000);");
            try { wait.waitForAllPresent(locator); } catch (Exception ignored) {}
        }
    }

    /**
     * Clicks on Add to Cart button
     */
    public void clickAddToCart() {
        wait.waitForClick(addToCartBtn).click();
    }
}