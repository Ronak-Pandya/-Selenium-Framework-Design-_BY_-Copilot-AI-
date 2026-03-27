package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import utils.DriverFactory;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {
    @Override
    public void onStart(ITestContext context) {
        Reporter.log("Suite started: " + context.getName(), true);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Reporter.log("PASSED: " + result.getName(), true);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = ScreenshotUtils.capture(DriverFactory.getDriver(), result.getName());
        Reporter.log("FAILED: " + result.getName(), true);
        if (screenshotPath != null) {
            Reporter.log("Screenshot: " + screenshotPath, true);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        Reporter.log("Suite finished: " + context.getName(), true);
    }
}

