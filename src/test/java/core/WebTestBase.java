package core;

import org.openqa.selenium.WebDriver;

import java.lang.reflect.Method;

public class WebTestBase extends BaseTest{
    @Override
    public void setUpTestEnvironment(String browser, String baseUrl) {
        driver = WebTestSetup.setup(browser, baseUrl);
        System.out.println("Thread ID: " + Thread.currentThread().getId());
    }
}
