package browser;

import org.openqa.selenium.WebDriver;

/**
 * this interface defines contract for creating WebDriver instances for different browsers.
 */
public interface BrowserFactory {
    WebDriver createDriver();
}