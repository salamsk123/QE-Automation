package core;

import org.openqa.selenium.WebDriver;

public class WebTestSetup {
    private WebTestSetup() {
    }

    public static WebDriver setup(String browser, String baseUrl){
        DriverManager.initDriver(browser);
        WebDriver driver = DriverManager.getDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.get(baseUrl);
        System.out.println("Page Title after navigation: " + driver.getTitle());
        System.out.println("Current URL after navigation: " + driver.getCurrentUrl());
        return driver;
    }
}
