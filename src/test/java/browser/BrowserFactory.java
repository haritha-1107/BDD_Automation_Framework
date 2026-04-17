package browser;

import org.openqa.selenium.WebDriver;

public interface BrowserFactory {
    WebDriver createDriver();
}