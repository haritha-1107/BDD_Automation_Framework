package browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.ConfigReader;

public class EdgeBrowser implements BrowserFactory {

    @Override
    public WebDriver createDriver() {
        System.setProperty("webdriver.edge.driver", ConfigReader.get("edgeDriverPath"));
        return new EdgeDriver();
    }
}