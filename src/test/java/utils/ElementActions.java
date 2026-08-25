package utils;

import core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import utils.reporting.ReportManager;

import java.time.Duration;
import java.util.List;
import static utils.reporting.ReportManager.*;

public class ElementActions {
    private WebDriver driver;
    private WebDriverWait wait;
    private WaitsUtil waitsUtil;
    private static final Logger log = LoggerUtil.getLogger(ElementActions.class);

    public ElementActions() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        this.waitsUtil = new WaitsUtil();
    }

    public WebElement getElement(By locator) {
        return waitsUtil.waitForVisibility(locator);
    }


    public void clickElement(By locator) {
        try {
            log.info("Clicking on element: {}", locator);
            ReportManager.info("Clickin on Element: " + locator);
            try{ waitsUtil.waitForAllOverlaysGone(); }catch(Exception ignored){}
            WebElement element = waitsUtil.waitForClickability(locator);
            try {
                element.click();
            } catch (org.openqa.selenium.ElementClickInterceptedException intercepted) {
                try{
                    waitsUtil.waitForAllOverlaysGone();
                }catch(Exception ignored){}
                try{
                    element.click();
                }catch(Exception e){
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                }
            }
                ReportManager.pass("Successfully click on Element: "+locator);
        }catch (Exception e){
            ReportManager.fail("Failed to click on Element: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void clickElement(By locator, Duration timeout) {
        try {
            log.info("Clicking on element: {}", locator);
            ReportManager.info("Clickin on Element: " + locator);
            try{ waitsUtil.waitForAllOverlaysGone(); }catch(Exception ignored){}
            WebElement element = waitsUtil.waitForClickability(locator, timeout);
            try {
                element.click();
            } catch (org.openqa.selenium.ElementClickInterceptedException intercepted) {
                try{
                    waitsUtil.waitForAllOverlaysGone();
                }catch(Exception ignored){}
                try{
                    element.click();
                }catch(Exception e){
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                }
            }
            ReportManager.pass("Successfully click on Element: "+locator);
        }catch (Exception e){
            ReportManager.fail("Failed to click on Element: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void enterText(By locator, String text) {
        try{
            ReportManager.info("Entering Text in the textBox: " + locator);
            log.info("Entering text in the textbox: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator);
            element.clear();
            element.sendKeys(text);
            ReportManager.pass("Successfully entered text in textbox: "+locator);
        }catch (Exception e){
            ReportManager.fail("Failed to Enter text in textbox: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void enterText(By locator, String text, Duration timeout) {
        try {
            ReportManager.info("Entering Text in the textBox: " + locator);
            log.info("Entering text in the textbox: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator,timeout);
            element.clear();
            element.sendKeys(text);
            ReportManager.pass("Successfully entered text in textbox: "+locator);
        }catch (Exception e){
            ReportManager.fail("Failed to Enter text in textbox: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    public String getElementText(By locator) {
        return getElement(locator).getText();
    }
    public boolean isElementDisplayed(By locator) {
        return getElement(locator).isDisplayed();
    }
    public boolean isElementEnabled(By locator) {
        return getElement(locator).isEnabled();
    }
    public void selectDropdownValue(By locator, List<String> list) {
        try{
            ReportManager.info("Selecting dropdown value(s): " + locator);
            log.info("Selecting dropdown value(s): {}", locator);
            Select dropdown = new Select(getElement(locator));
            if (dropdown.isMultiple()) {
                dropdown.deselectAll();
                for (String value : list) {
                    dropdown.selectByValue(value);
                }
            } else {
                if (list == null || list.isEmpty()) {
                    throw new IllegalArgumentException("Value list is empty for non-multiple dropdown: " + locator);
                }
                dropdown.selectByValue(list.get(0));
            }
            ReportManager.pass("Successfully selected dropdown value(s): " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to select dropdown value(s): " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void actionClick(By locator) {
        try{
            log.info("Hovering and Clicking on element: {}", locator);
            ReportManager.info("Hover and click on Element: " + locator);
            WebElement element = waitsUtil.waitForClickability(locator);
            Actions actions = new Actions(driver);
            actions.moveToElement(element).click().build().perform();
            ReportManager.pass("Successfully action-clicked element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to action-click element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void jsClick(By locator) {
        try{
            log.info("Clicking on element using jsClick: {}", locator);
            ReportManager.info("JS click on Element: " + locator);
            WebElement element = getElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            ReportManager.pass("Successfully js-clicked element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to js-click element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public boolean clickIfPresent(By locator) {
        try {
            List<WebElement> elements = driver.findElements(locator);
            if (elements == null || elements.isEmpty()) {
                return false;
            }
            WebElement element = elements.get(0);
            try {
                element.click();
                ReportManager.pass("Clicked element (present): " + locator);
                return true;
            } catch (Exception e) {
                try {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                    ReportManager.pass("JS-clicked element (present): " + locator);
                    return true;
                } catch (Exception ex) {
                    return false;
                }
            }
        } catch (Exception e) {
            return false;
        }
    }
    public void jsExecutor(By locator, String argument) {
        try{
            ReportManager.info("Executing JS on Element: " + locator + " script: " + argument);
            WebElement element = getElement(locator);
            ((JavascriptExecutor) driver).executeScript(argument, element);
            ReportManager.pass("Successfully executed JS on element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to execute JS on element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void hoverOverElement(By locator) {
        try{
            ReportManager.info("Hovering over element: " + locator);
            log.info("Hovering over element: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator);
            Actions actions = new Actions(driver);
            actions.moveToElement(element).perform();
            ReportManager.pass("Successfully hovered over element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to hover over element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void doubleClick(By locator) {
        try{
            ReportManager.info("Double clicking on element: " + locator);
            log.info("Double clicking on element: {}", locator);
            WebElement element = waitsUtil.waitForClickability(locator);
            Actions actions = new Actions(driver);
            actions.doubleClick(element).perform();
            ReportManager.pass("Successfully double-clicked element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to double-click element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void rightClick(By locator) {
        try{
            ReportManager.info("Right-clicking on element: " + locator);
            log.info("Right-clicking on element: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator);
            Actions actions = new Actions(driver);
            actions.contextClick(element).perform();
            ReportManager.pass("Successfully right-clicked element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to right-click element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void dragAndDrop(By sourceLocator, By targetLocator) {
        try{
            ReportManager.info("Dragging element from " + sourceLocator + " to " + targetLocator);
            log.info("Dragging element from {} to {}", sourceLocator, targetLocator);
            WebElement source = waitsUtil.waitForVisibility(sourceLocator);
            WebElement target = waitsUtil.waitForVisibility(targetLocator);
            Actions actions = new Actions(driver);
            actions.dragAndDrop(source, target).perform();
            ReportManager.pass("Successfully dragged element to target: " + targetLocator);
        }catch (Exception e){
            ReportManager.fail("Failed to drag and drop element from " + sourceLocator + " to " + targetLocator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void scrollIntoView(By locator) {
        try{
            ReportManager.info("Scrolling into view: " + locator);
            log.info("Scrolling into view: {}", locator);
            WebElement element = getElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            ReportManager.pass("Successfully scrolled into view: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to scroll into view: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public String getAttribute(By locator, String attribute) {
        try{
            ReportManager.info("Getting attribute '" + attribute + "' from: " + locator);
            log.info("Getting attribute '{}' from {}", attribute, locator);
            String value = getElement(locator).getAttribute(attribute);
            ReportManager.pass("Successfully got attribute '" + attribute + "' from: " + locator);
            return value;
        }catch (Exception e){
            ReportManager.fail("Failed to get attribute '" + attribute + "' from: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void clearText(By locator) {
        try{
            ReportManager.info("Clearing text of element: " + locator);
            log.info("Clearing text of element: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator);
            element.clear();
            ReportManager.pass("Successfully cleared text of element: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to clear text of element: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void selectDropdownByVisibleText(By locator, String text) {
        try{
            ReportManager.info("Selecting dropdown by visible text: " + locator);
            log.info("Selecting dropdown by visible text: {}", locator);
            Select dropdown = new Select(getElement(locator));
            dropdown.selectByVisibleText(text);
            ReportManager.pass("Successfully selected dropdown by visible text: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to select dropdown by visible text: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void selectDropdownByIndex(By locator, int index) {
        try{
            ReportManager.info("Selecting dropdown by index: " + locator + " index: " + index);
            log.info("Selecting dropdown by index: {} index: {}", locator, index);
            Select dropdown = new Select(getElement(locator));
            dropdown.selectByIndex(index);
            ReportManager.pass("Successfully selected dropdown by index: " + locator);
        }catch (Exception e){
            ReportManager.fail("Failed to select dropdown by index: " + locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
