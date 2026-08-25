package runners;

import core.BaseTest;
import core.WebTestBase;
import org.testng.annotations.Test;
import utils.reporting.ReportManager;

public class TestNGRunner extends WebTestBase {
    @Test
    public void test1(){
        System.out.println("This is test method");
        System.out.println("The thread number is: "+ Thread.currentThread().getId());
        ReportManager.info("Checking the Test method");
    }

    @Test
    public void test2(){
        System.out.println("This is test method");
        System.out.println("The thread number is: "+ Thread.currentThread().getId());
        ReportManager.info("Checking the Test method");
    }
}
