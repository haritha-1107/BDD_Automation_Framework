package base;

import browser.BrowserFactory;
import browser.ChromeBrowser;
import browser.EdgeBrowser;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

/**
 * This class manages WebDriver setup and teardown
 */
public class BaseTest {

    private static WebDriver driver;

    /**
     * Gets WebDriver instance
     */
    public static WebDriver getDriver() {
           return driver;
    }

    /**
     * Initializes WebDriver based on browser config
     */
    public void setup() {
        String browser = ConfigReader.get("browser");

        BrowserFactory factory;

        if (browser.equalsIgnoreCase("edge")) {
            factory = new EdgeBrowser();
        } else {
            factory = new ChromeBrowser();
        }

        driver = factory.createDriver();
        driver.manage().window().maximize();
    }

    /**
     * Closes browser and quits WebDriver
     */
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}