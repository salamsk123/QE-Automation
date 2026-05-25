package runners;

import core.BaseTest;
import org.testng.annotations.Test;
import utils.ReportManager;

public class TestNGRunner extends BaseTest {
    @Test
    public void test1(){
        System.out.println("This is test method");
        System.out.println("The thread number is: "+ Thread.currentThread().getId());
        System.out.println("Report Manager Hashes: "+System.identityHashCode(ReportManager.getTest()));
//        ReportManager.getTest().info("Checking the Test method");
    }

    @Test
    public void test2(){
        System.out.println("This is test method");
        System.out.println("The thread number is: "+ Thread.currentThread().getId());
        System.out.println("Report Manager Hashes: "+System.identityHashCode(ReportManager.getTest()));
//        ReportManager.getTest().info("Checking the Test method");
    }
}
