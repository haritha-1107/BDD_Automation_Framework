package hooks;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtentReportManager;
import utils.ScreenshotUtil;

/**
 * This class manages test hooks
 */
public class Hooks extends BaseTest {

    private static final ExtentReports extent = ExtentReportManager.getInstance();
    private static ExtentTest test;

    /**
     * Sets up test before each scenario
     */
    @Before
    public void setUp(Scenario scenario) {
        test = extent.createTest(scenario.getName());
        setup();
    }

    /**
     * Performs teardown after each scenario
     */
    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.takeScreenshot();
            scenario.attach(screenshot, "image/png", scenario.getName());
            test.log(Status.FAIL, "Scenario Failed");
            test.addScreenCaptureFromBase64String(
                    java.util.Base64.getEncoder().encodeToString(screenshot),
                    "Failure Screenshot"
            );
        } else {
            test.log(Status.PASS, "Scenario Passed");
        }

        super.tearDown();
    }

    /**
     * Flushes extent report after execution
     */
    @AfterAll
    public static void flushReport() {
        ExtentReportManager.getInstance().flush();
    }

}