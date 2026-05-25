package test.hooks;

import core.ConfigReader;
import core.DriverManager;
import core.context.TestContext;
import io.cucumber.java.*;
import org.openqa.selenium.*;
import utils.ReportManager;
import utils.ScreenshotUtil;

public class Hooks {
    protected WebDriver driver;
    public static TestContext testContext;
    @Before
    public void setUp(Scenario scenario) {
        String browser = ConfigReader.getProperty("browser");
        String baseUrl = ConfigReader.getProperty("baseUrl");
        ReportManager.createTest(scenario.getName());
        testContext = new TestContext();
        DriverManager.initDriver(browser);
        driver =  DriverManager.getDriver();
        driver.manage().deleteAllCookies();
        driver.get(baseUrl);
        System.out.println("Thread ID: " + Thread.currentThread().getId());
        System.out.println("Report Manager Hashes: "+System.identityHashCode(ReportManager.getTest()));
    }

    @After
    public void tearDown(Scenario scenario) {
        if(scenario.isFailed()){
            String path = ScreenshotUtil.capture(scenario.getName());
            ReportManager.getTest().fail("Test Failed").addScreenCaptureFromPath(path);
        }
        else{
            ReportManager.getTest().pass("Test Passed");
        }
        testContext.getScenarioContext().clear();
        DriverManager.quitDriver();
        ReportManager.unload();
    }
}
