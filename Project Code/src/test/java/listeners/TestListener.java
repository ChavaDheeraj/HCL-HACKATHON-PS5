package listeners;

import com.aventstack.extentreports.*;
import org.testng.*;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String path = ScreenshotUtil.capture(result.getName());

        test.get().fail(result.getThrowable());

        try {
            test.get().addScreenCaptureFromPath(path);
        } catch (Exception e) {
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}