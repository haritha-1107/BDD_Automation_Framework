package base;

import browser.BrowserFactory;
import browser.ChromeBrowser;
import browser.EdgeBrowser;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;



public class BaseTest {

    private static WebDriver driver;

    public static WebDriver getDriver() {
           return driver;
    }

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

    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }


}