package utils.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

class ExtentReporter implements Reporter {
    private static ExtentReports extent;
    private static final Object lock = new Object();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static ExtentReports getExtent(){
        if(extent==null){
            synchronized (lock) {
                if(extent == null) {
                    extent = new ExtentReports();
                    ExtentSparkReporter reporter = new ExtentSparkReporter("target/report.html");
                    extent.attachReporter(reporter);
                }
            }
        }
        return extent;
    }
    private ExtentTest getCurrentTest() {
        ExtentTest currentTest = test.get();
        if (currentTest == null) {
            throw new IllegalStateException("No active report test for current thread.");
        }
        return currentTest;
    }
    @Override
    public void startTest(String testName) {
        if(test.get() == null) {
            ExtentTest extentTest = getExtent().createTest(testName);
            test.set(extentTest);
        }
    }

    @Override
    public void endTest() {
        test.remove();
    }

    @Override
    public void info(String message) {
        getCurrentTest().info(message);
    }

    @Override
    public void pass(String message) {
        getCurrentTest().pass(message);
    }

    @Override
    public void fail(String message) {
        getCurrentTest().fail(message);
    }

    @Override
    public void fail(Throwable throwable) {
        getCurrentTest().fail(throwable);
    }

    @Override
    public void skip(String message) {
        getCurrentTest().skip(message);
    }

    @Override
    public void retry(String message) {
        getCurrentTest().info("Retry "+message);
    }

    @Override
    public void attachScreenshot(String path) {
        getCurrentTest().addScreenCaptureFromPath(path);
    }

    public void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
