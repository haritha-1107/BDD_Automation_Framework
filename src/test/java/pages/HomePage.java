package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtil;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WaitUtil wait;
    private Actions actions;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver);
        this.actions = new Actions(driver);
    }

    private By searchBox      = By.id("search");
    private By suggestionList = By.cssSelector("[data-test='@web/Search/SearchTypeahead/SearchTypeaheadLink']");


    private By menuLink = By.cssSelector("[data-test='@web/Header/MainMenuLink']");
    private By pageTitle = By.cssSelector("h1[data-test='page-title']");
    //private By menuItem = By.cssSelector("[data-test='@web/component-header/CategoryLink']");


    public void enterSearchText(String item) {
        WebElement input = wait.waitForVisibility(searchBox);
        input.clear();
        input.sendKeys(item);
        wait.waitForVisibility(suggestionList);
    }

    public void clickFirstSuggestion() {
        try {
            wait.waitForClick(suggestionList).click();
        } catch (Exception e) {
            WebElement el = driver.findElement(suggestionList);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
        waitForPageLoad("searchTerm");
    }


    private void waitForPageLoad(String urlKeyword) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.urlContains(urlKeyword));
            wait.waitForVisibility(pageTitle);
        } catch (Exception e) {
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10)).until(d ->
                        ((JavascriptExecutor) d)
                                .executeScript("return document.readyState").equals("complete")
                );
            } catch (Exception ignored) {}
        }
    }


    public String geturl(){
        return driver.getCurrentUrl();
    }

    public void navigateToUrl(String url) {
        driver.get(url);
    }

    public void clickMenu(String value) {
        List<WebElement> links = driver.findElements(menuLink);

        for (WebElement link : links) {
            String label = link.getAttribute("aria-label");
            if (label != null && label.equalsIgnoreCase(value)) {
                link.click();
                return;
            }
        }
    }

    public void hoverAndSelectMenuItem(String menu, String subMenu) {
        // Hover over main menu
        By menuLocator = By.xpath("//a[@data-test='@web/component-header/CategoryLink']//span[normalize-space()='" + menu + "']");
        actions.moveToElement(wait.waitForVisibility(menuLocator)).perform();

        // Click sub menu
        By subMenuLocator = By.xpath("//a[@data-test='@web/component-header/CategoryLink'][.//span[normalize-space()='" + subMenu + "']]");
        wait.waitForClick(subMenuLocator).click();
    }
}
