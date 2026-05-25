package utils;

import core.ConfigReader;
import core.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


import java.time.Duration;
import java.util.List;

//waitForClickability and waitForVisibility methods are developed completely
//We can refer those and create other methods similarly
public class WaitsUtil {
    private WebDriver driver;
    private Duration defaultTimeout;
    private Duration polling;

    public WaitsUtil() {
        this.driver = DriverManager.getDriver();
        this.defaultTimeout = Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout")));
        this.polling = Duration.ofMillis(500);
    }
    private Wait<WebDriver> getFluentWait(Duration timeout) {
        return new FluentWait<>(driver).withTimeout(timeout).pollingEvery(polling).ignoring(NoSuchElementException.class).ignoring(StaleElementReferenceException.class);
    }

    public WebElement waitForClickability(By locator) {
        return waitForClickability(locator, defaultTimeout);
    }
    public WebElement waitForClickability(By locator, Duration timeout) {
        return getFluentWait(timeout).until(driver -> {
            List<WebElement> elements = driver.findElements(locator);
            if (!elements.isEmpty()) {
                WebElement ele = elements.get(0);
                if (ele.isDisplayed() && ele.isEnabled()) {
                    return ele;
                }
            }
            return null;
        });
    }

    public  WebElement waitForVisibility(By locator) {
        return waitForVisibility(locator, defaultTimeout);
    }
    public WebElement waitForVisibility(By locator, Duration timeout) {
        return getFluentWait(timeout).until(driver ->
                driver.findElement(locator).isDisplayed()
                        ? driver.findElement(locator)
                        : null
        );
    }
}
