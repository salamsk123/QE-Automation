package core;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtil;
import static utils.ReportManager.*;

public class Listeners implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        createTest(result.getMethod().getMethodName());
        getTest().info("Test started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        getTest().pass("Test passed");
        unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        String path = ScreenshotUtil.capture(result.getName());
        getTest().fail(result.getThrowable()).addScreenCaptureFromPath(path);
        unload();
    }

    @Override
    public void onTestSkipped(ITestResult result){
        getTest().skip("Test Skipped");
        unload();
    }
}
