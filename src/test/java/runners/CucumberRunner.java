package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.*;
import utils.ReportManager;

@CucumberOptions(features = "src/test/java/features", glue = {"tests.stepDefinitions", "test.hooks"}, plugin = {"pretty", "html:target/cucumber-report.html"})
public class CucumberRunner extends AbstractTestNGCucumberTests {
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