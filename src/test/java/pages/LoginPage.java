package pages;

import core.ConfigReader;
import core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class LoginPage extends BasePage {
    private By usernameByName = By.name("username");
    private By passwordByName = By.name("password");
    private By loginButtonByXPath = By.xpath("//button[contains(.,'Login') or contains(.,'Log in')]");

    public void userLogin(String username, String password){
        try {
            elementActions.enterText(usernameByName, username);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }

        try {
            elementActions.enterText(passwordByName, password);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        try {
            elementActions.clickElement(loginButtonByXPath);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    public boolean isLoggedIn(){
        try {
            WebDriver driver = DriverManager.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            By[] dashboardIndicators = {
                By.xpath("//h1[contains(.,'Dashboard')]"),
                By.xpath("//h6[contains(.,'Dashboard')]"),
                By.xpath("//span[contains(.,'Dashboard')]"),
                By.xpath("//button[contains(.,'My Actions')]"),
                By.xpath("//div[@class='dashboardTable']"),
                By.xpath("//main")
            };
            for (By indicator : dashboardIndicators) {
                try {
                    WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(indicator));
                    if (element != null && element.isDisplayed()) {
                        System.out.println("Dashboard indicator found: " + indicator);
                        return true;
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            try {
                WebElement loginButton = driver.findElement(By.xpath("//button[contains(.,'Login') or contains(.,'Log in')]"));
                if (loginButton != null && loginButton.isDisplayed()) {
                    System.out.println("✗ Still on login page - login failed");
                    return false;
                }
            } catch (Exception e) {
                return true;
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error checking login status: " + e.getMessage());
            return false;
        }
    }

    public void navigateToLoginPage() {
        String loginUrl = ConfigReader.getProperty("baseUrl");
        DriverManager.getDriver().navigate().to(loginUrl); //We need to implement this in ELementActions
        System.out.println("✓ Navigated to login page: " + loginUrl);
    }

    public Map<String, String> getSessionCookies() {
        Map<String, String> cookieMap = new HashMap<>();
        Set<Cookie> cookies = DriverManager.getDriver().manage().getCookies(); // We need to implement this in ElementActions
        for (Cookie cookie : cookies) {
            cookieMap.put(cookie.getName(), cookie.getValue());
            System.out.println("  Cookie: " + cookie.getName() + " = " + cookie.getValue());
        }
        return cookieMap;
    }

    public String buildCookieHeader(Map<String, String> cookieMap) {
        StringBuilder cookieHeader = new StringBuilder();
        for (Map.Entry<String, String> entry : cookieMap.entrySet()) {
            if (cookieHeader.length() > 0) cookieHeader.append("; ");
            cookieHeader.append(entry.getKey()).append("=").append(entry.getValue());
        }
        return cookieHeader.toString();
    }
}
