package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {
    private static ExtentReports extent;
    private static final Object lock = new Object();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    public static ExtentReports getInstance(){
        if(extent==null){
            synchronized (lock) {
                if(extent == null) {
                    extent = new ExtentReports();
                    ExtentSparkReporter reporter = new ExtentSparkReporter("target/report.html");
                    extent.attachReporter(reporter);
                }
            }
        }
    return  extent;
    }

    public static void createTest(String name){
        test.set(getInstance().createTest(name));
    }

    public static ExtentTest getTest(){
        return test.get();
    }

    public static void unload() {
        test.remove();
    }
    public static void flush(){
        if(extent != null){
            extent.flush();
        }
    }
}
