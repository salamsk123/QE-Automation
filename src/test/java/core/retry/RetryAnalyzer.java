package core.retry;

import core.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import utils.reporting.ReportManager;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int currentRetry = 0;
    private int maxRetry;

    public RetryAnalyzer(){
        try {
            String retry = ConfigReader.getProperty("retryCount");
            this.maxRetry = (retry != null) ? Integer.parseInt(retry) : 1;
        }catch (Exception e){
//            maxRetry = 1;
            throw new RuntimeException("Invalid retryCount configuration", e);
        }
    }

    @Override
    public boolean retry(ITestResult result){
        if(currentRetry < maxRetry){
            currentRetry++;
            System.out.println("Retrying test "+result.getName()+" | Attempt: "+currentRetry);
            ReportManager.info("Retry-" + currentRetry + " triggered for test: " + result.getName());
        return true;
        }
    return false;
    }

}
