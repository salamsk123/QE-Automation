package test.hooks;

import core.ConfigReader;
import core.DriverManager;
import core.WebTestSetup;
import core.context.TestContextManager;
import core.lifecycle.DefaultLifeCycle;
import core.lifecycle.TestLifeCycle;
import io.cucumber.java.*;
import org.openqa.selenium.*;
import utils.reporting.ReportManager;
import utils.ScreenshotUtil;

public class Hooks {
    protected WebDriver driver;
    private final TestLifeCycle lifecycle = new DefaultLifeCycle();
    @Before
    public void setUp(Scenario scenario) {
        String browser = ConfigReader.getProperty("browser");
        String baseUrl = ConfigReader.getProperty("baseUrl");
        lifecycle.start(scenario.getName());
        ReportManager.startTest(scenario.getName());
        driver = WebTestSetup.setup(browser,baseUrl);
//        testContext = new TestContext();
//        TestContextManager.getContext(); lifeCycle already handles it..
//        DriverManager.initDriver(browser); lifeCycle already handles it..
//        driver =  DriverManager.getDriver(); WebTestSetup handles it..
//        driver.manage().deleteAllCookies(); WebTestSetup handles it..
//        driver.manage().window().maximize(); WebTestSetup handles it..
//        driver.get(baseUrl); WebTestSetup handles it..
        try{
            Thread.sleep(1000);
        }catch(InterruptedException ignored){}
        System.out.println("Thread ID: " + Thread.currentThread().getId());
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String path = ScreenshotUtil.capture(scenario.getName());
            ReportManager.fail("Test Failed");
            ReportManager.attachScreenshot(path);
        } else {
            ReportManager.pass("Test Passed");
        }
        lifecycle.end();
        ReportManager.endTest();
    }
}
