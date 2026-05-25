package core;

import org.openqa.selenium.WebDriver;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private  DriverManager(){

    }
    public static void initDriver(String browser) {
//        String browser = ConfigReader.getProperty("browser");
        WebDriver driverInstance = WebDriverFactory.createDriver(browser);
        driver.set(driverInstance);
    }
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new RuntimeException("Driver not initialized.");
        }
        return driver.get();
    }
    public static void quitDriver() {
        WebDriver driverInstance = driver.get();
        if (driverInstance != null) {
            driverInstance.quit();
            driver.remove();
        }
    }
}
