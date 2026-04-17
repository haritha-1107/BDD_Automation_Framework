package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import pages.HomePage;
import pages.SearchResultsPage;
import utils.JsonDataReader;

/**
 * This class contains step definitions for search functionality
 */
public class SearchSteps {

    private static final Logger log = LogManager.getLogger(SearchSteps.class);

    private HomePage home = new HomePage(BaseTest.getDriver());
    private SearchResultsPage results = new SearchResultsPage(BaseTest.getDriver());

    /**
     * Navigates to application homepage
     */
    @Given("user navigates to the {string} homepage")
    public void navigateTo(String key) {
        String url = JsonDataReader.get(key);
        log.info("Navigating to homepage: {}", url);
        home.navigateToUrl(url);
    }

    /**
     * Enters text in search bar
     */
    @When("user types {string} in the search bar")
    public void enterTextInSearchBar(String key) {
        String item = JsonDataReader.get(key);
        log.info("Entering text in search bar: {}", item);
        home.enterSearchText(item);
    }

    /**
     * Clicks on first search suggestion
     */
    @And("clicks on the first search suggestion")
    public void clickFirstSearchSuggestion() {
        log.info("Clicking on first search suggestion");
        home.clickFirstSuggestion();
    }

    /**
     * Verifies results page is displayed
     */
    @Then("the results page should be displayed")
    public void verifyResultsPageIsDisplayed() {
        boolean isDisplayed = results.isResultsPageDisplayed();
        log.info("Verifying results page display. Status: {}", isDisplayed);

        Assert.assertTrue(isDisplayed, "Search results not visible");
    }

    /**
     * Verifies results header text
     */
    @Then("the user will see results text contains {string}")
    public void verifyResultItem(String key) {
        String expected = JsonDataReader.get(key);
        String header = results.getResultsHeaderText();

        log.info("Verifying results header. Expected contains: {}", expected);
        log.info("Actual header text: {}", header);

        Assert.assertTrue(header.contains(expected),
                "Expected '" + expected + "' but got '" + header + "'");
    }
}