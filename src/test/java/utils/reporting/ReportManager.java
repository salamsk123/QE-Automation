package utils.reporting;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {
    private static final Reporter reporter = new ExtentReporter();

    private ReportManager() {
    }

    public static void startTest(String name) {
        reporter.startTest(name);
    }

    public static void info(String message) {
        reporter.info(message);
    }

    public static void pass(String message) {
        reporter.pass(message);
    }

    public static void fail(String message) {
        reporter.fail(message);
    }

    public static void fail(Throwable throwable) {
        reporter.fail(throwable);
    }

    public static void skip(String message) {
        reporter.skip(message);
    }

    public static void retry(String message) {reporter.retry(message);}

    public static void attachScreenshot(String path) {
        reporter.attachScreenshot(path);
    }

    public static void endTest() {
        reporter.endTest();
    }

    public static void flush() {
        reporter.flush();
    }
}
