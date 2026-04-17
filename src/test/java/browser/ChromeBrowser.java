package browser;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This class creates Chrome browser instance
 */
public class ChromeBrowser implements BrowserFactory {

    /**
     * Creates Chrome WebDriver instance
     */
    @Override
    public WebDriver createDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }
}