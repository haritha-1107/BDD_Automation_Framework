package utils;

import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * This class captures screenshots on failure
 */
public class ScreenshotUtil {

    /**
     * Takes screenshot and returns as byte array
     */
    public static byte[] takeScreenshot() {
        WebDriver driver = BaseTest.getDriver();
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }


}