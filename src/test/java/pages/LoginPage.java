package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private By usernameField = By.id("username");
    private By passwordField = By.id("username");
    private By loginButton = By.id("username");

    public void userLogin(String username, String password){
        elementActions.enterText(usernameField, username);
        elementActions.enterText(passwordField, password);
        elementActions.clickElement(loginButton);
    }
}
