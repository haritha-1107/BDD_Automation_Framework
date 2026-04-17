package browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.ConfigReader;


/**
 * This class creates Edge browser instance
 */
public class EdgeBrowser implements BrowserFactory {

    /**
     * Creates Edge WebDriver instance
     */
    @Override
    public WebDriver createDriver() {
        System.setProperty("webdriver.edge.driver", ConfigReader.get("edgeDriverPath"));
        return new EdgeDriver();
    }
}