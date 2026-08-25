package runners;

import core.ConfigReader;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.*;
import utils.reporting.ReportManager;

@CucumberOptions(features = "src/test/java/features", glue = {"tests.stepDefinitions", "test.hooks"}, plugin = {"pretty", "html:target/cucumber-report.html"})
public class CucumberRunner extends AbstractTestNGCucumberTests {
    @BeforeSuite(alwaysRun = true)
    public void initialize() {
        String tags = ConfigReader.getProperty("cucumber.tags");
        if (tags != null && !tags.isBlank()) {
            System.setProperty("cucumber.filter.tags", tags);
        }
    }
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @AfterClass
    public void tearDownSuite() {
        ReportManager.flush();
    }
}