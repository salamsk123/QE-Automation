package utils;

import core.ConfigReader;
import core.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


import java.time.Duration;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;

public class WaitsUtil {
    private WebDriver driver;
    private Duration defaultTimeout;
    private Duration polling;

    public WaitsUtil() {
        this.driver = DriverManager.getDriver();
        this.defaultTimeout = Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout")));
        this.polling = Duration.ofMillis(500);
    }
    private static final List<By> COMMON_OVERLAYS = Collections.unmodifiableList(Arrays.asList(
            By.cssSelector(".oxd-form-loader"),
            By.cssSelector(".loading-overlay"),
            By.cssSelector(".spinner")));
    private Wait<WebDriver> getFluentWait(Duration timeout) {
        return new FluentWait<>(driver).withTimeout(timeout).pollingEvery(polling).ignoring(NoSuchElementException.class).ignoring(StaleElementReferenceException.class).ignoring(WebDriverException.class);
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
        return getFluentWait(timeout).until(driver -> {
            List<WebElement> elements = driver.findElements(locator);
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                return elements.get(0);
            }
            return null;
        });
    }

    public boolean waitForInvisibility(By locator) {
        return waitForInvisibility(locator, defaultTimeout);
    }

    public boolean waitForInvisibility(By locator, Duration timeout) {
        return getFluentWait(timeout).until(driver -> {
            List<WebElement> elements = driver.findElements(locator);
            return elements.isEmpty() || !elements.get(0).isDisplayed();
        });
    }

    public void waitForAllOverlaysGone() {
        for (By overlay : COMMON_OVERLAYS) {
            try{
                waitForInvisibility(overlay, Duration.ofSeconds(5));
            }catch(Exception ignored){}
        }
    }
}
