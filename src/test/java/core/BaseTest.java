package core;

import core.lifecycle.DefaultLifeCycle;
import core.lifecycle.TestLifeCycle;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.reporting.ReportManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;

//@Listeners(core.retry.RetryListener.class) this is another way of invoking listeners, one way is to invoke it in testng.xml which we already did
public abstract class BaseTest {
    protected WebDriver driver;
    private TestLifeCycle lifeCycle = new DefaultLifeCycle();
    @Parameters({"browser", "baseUrl"})
    @BeforeMethod
    public void setUp(@Optional String browser, @Optional String baseUrl, Method method) {
        browser = (browser != null) ? browser : ConfigReader.getProperty("browser");
        baseUrl = (baseUrl != null) ? baseUrl : ConfigReader.getProperty("baseUrl");
        lifeCycle.start(method.getName());
        setUpTestEnvironment(browser, baseUrl);
//        ReportManager.startTest(method.getName()); lifeCycle already handles it..
//        DriverManager.initDriver(browser); lifeCycle already handles it..
//        driver =  DriverManager.getDriver(); WebTestSetup handles it..
//        driver.manage().deleteAllCookies(); WebTestSetup handles it..
//        driver.get(baseUrl); WebTestSetup handles it..
//        driver.manage().window().maximize(); WebTestSetup handles it..
    }
    protected abstract void setUpTestEnvironment(String browser, String baseUrl);

    @AfterMethod
    public void tearDown(ITestResult result) {
        lifeCycle.end();
//        DriverManager.quitDriver(); lifeCycle already handles it..
    }

    @AfterSuite
    public void tearDownSuite(){
        ReportManager.flush();
        DataManager.clearCache();
    }
}
