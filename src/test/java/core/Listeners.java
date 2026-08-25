package core;

import io.cucumber.java.be.I;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtil;
import utils.reporting.ReportManager;
import static com.aventstack.extentreports.model.service.TestService.createTest;

public class Listeners implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        ReportManager.startTest(result.getMethod().getMethodName());
        ReportManager.info("Test started: " + result.getName());

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        ReportManager.pass("Test passed");
        ReportManager.endTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        String path = ScreenshotUtil.capture(result.getName());
        ReportManager.fail(result.getThrowable());
        ReportManager.attachScreenshot(path);
        if (!result.wasRetried()) {
            ReportManager.endTest();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        if (result.getTestClass().getName().contains("CucumberRunner")) {
            return;
        }
        if (result.getThrowable() != null) {
            return;
        }
        ReportManager.skip("Test Skipped");
        ReportManager.endTest();
    }

}
