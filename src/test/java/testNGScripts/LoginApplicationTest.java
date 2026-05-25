package testNGScripts;

import core.BaseTest;
import core.DataManager;
import models.LoginData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import tools.jackson.databind.JsonNode;

public class LoginApplicationTest extends BaseTest {

    @Test
    public void loginApplicationTest(){
        JsonNode data = DataManager.getTestData("login.json","validUser");
        LoginPage loginPage = new LoginPage();
        String username = data.get("username").asString();
        String password = data.get("password").asString();
        loginPage.userLogin(username,password);

//        This is an alternative way to fetch data by using POJO
        LoginData loginData = DataManager.getPojoData("login.json","validUser", LoginData.class);
        loginPage.userLogin(loginData.getUsername(), loginData.getPassword());
    }
}
