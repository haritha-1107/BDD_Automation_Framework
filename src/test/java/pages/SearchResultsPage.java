package pages;

import org.openqa.selenium.*;

import utils.WaitUtil;


public class SearchResultsPage {
    private WebDriver driver;
    private WaitUtil wait;

    /**
     * Constructor to initialize driver and wait utilities
     */
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver);
    }

    private By resultText = By.cssSelector("[data-test='text-quill-insert-1']");


    /**
     * Checks if search results page is displayed
     */
    public boolean isResultsPageDisplayed() {
        return wait.waitForVisibility(resultText).isDisplayed();
    }

    /**
     * Gets the header text from search results page
     */
    public String getResultsHeaderText() {
        return wait.waitForVisibility(resultText).getText();
    }

}