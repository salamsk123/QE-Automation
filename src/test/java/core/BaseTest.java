package core;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ReportManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;
import java.time.Duration;

//@Listeners(core.retry.RetryListener.class) this is another way of invoking listeners, one way is to invoke it in testng.xml which we already did
public class BaseTest {
    protected WebDriver driver;
    @Parameters({"browser", "baseUrl"})
    @BeforeMethod
    public void setUp(@Optional String browser, @Optional String baseUrl, Method method) {
        browser = (browser != null) ? browser : ConfigReader.getProperty("browser");
        baseUrl = (baseUrl != null) ? baseUrl : ConfigReader.getProperty("baseUrl");
//        ReportManager.createTest(method.getName());
        DriverManager.initDriver(browser);
        driver =  DriverManager.getDriver();
        driver.manage().deleteAllCookies();
        driver.get(baseUrl);
        System.out.println("Thread ID: " + Thread.currentThread().getId());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String path = ScreenshotUtil.capture(result.getName());
            System.out.println("Screenshot: " + path);
        }
        DriverManager.quitDriver();
    }

    @AfterSuite
    public void tearDownSuite(){
        ReportManager.flush();
        DataManager.clearCache();
    }
}
