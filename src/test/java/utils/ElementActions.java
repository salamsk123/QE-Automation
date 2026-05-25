package utils;

import core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import java.time.Duration;
import java.util.List;
import static utils.ReportManager.*;


//Just work "Click Element" and EnterText methods completely
//You can implement other methods as well in the same pattern for all other actions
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
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public void clickElement(By locator) {
        try {
            log.info("Clicking on element: {}", locator);
            getTest().info("Clickin on Element: " + locator);
            WebElement element = waitsUtil.waitForClickability(locator);
            element.click();
            getTest().pass("Successfully click on Element: "+locator);
        }catch (Exception e){
            getTest().fail("Failed to click on Element: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void clickElement(By locator, Duration timeout) {
        try {
            log.info("Clicking on element: {}", locator);
            getTest().info("Clickin on Element: " + locator);
            WebElement element = waitsUtil.waitForClickability(locator, timeout);
            element.click();
            getTest().pass("Successfully click on Element: "+locator);
        }catch (Exception e){
            getTest().fail("Failed to click on Element: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void enterText(By locator, String text) {
        try{
            getTest().info("Entering Text in the textBox: " + locator);
            log.info("Entering text in the textbox: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator);
            element.clear();
            element.sendKeys(text);
            getTest().pass("Successfully entered text in textbox: "+locator);
        }catch (Exception e){
            getTest().fail("Failed to Enter text in textbox: "+locator);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void enterText(By locator, String text, Duration timeout) {
        try {
            getTest().info("Entering Text in the textBox: " + locator);
            log.info("Entering text in the textbox: {}", locator);
            WebElement element = waitsUtil.waitForVisibility(locator,timeout);
            element.clear();
            element.sendKeys(text);
            getTest().pass("Successfully entered text in textbox: "+locator);
        }catch (Exception e){
            getTest().fail("Failed to Enter text in textbox: "+locator);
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
        Select dropdown = new Select(getElement(locator));
        if (dropdown.isMultiple()) {
            for (WebElement element : dropdown.getOptions()) {
                element.click();
                //Write the remaining code here..
            }
        } else {
            dropdown.selectByValue(list.get(0));
        }
    }
    public void actionClick(By locator) {
        log.info("Hovering and Clicking on element: {}", locator);
        WebElement element = getElement(locator);
        Actions actions = new Actions(driver);
        Action action = actions.moveToElement(element).build();
        action.perform();
    }
    public void jsClick(By locator) {
        log.info("Clicking on element using jsClick: {}", locator);
        WebElement element = getElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
    public void jsExecutor(By locator, String argument) {
        WebElement element = getElement(locator);
        ((JavascriptExecutor) driver).executeScript(argument, element);
    }
}
