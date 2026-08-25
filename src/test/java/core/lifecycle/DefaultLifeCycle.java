package core.lifecycle;

import core.DriverManager;
import core.context.TestContextManager;

public class DefaultLifeCycle implements TestLifeCycle {

    @Override
    public void start(String testName) {
        TestContextManager.getContext();
//        ReportManager.startTest(testName);
    }

    @Override
    public void end() {
        TestContextManager.clearContext();
        DriverManager.quitDriver();
//        ReportManager.endTest();
    }
}
