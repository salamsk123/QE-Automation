package testNGScripts;

import api.responseValidator.ResponseValidator;
import api.services.UserService;
import core.BaseTest;
import core.DataManager;
import io.restassured.response.Response;
import models.LoginData;
import org.testng.annotations.Test;
import pages.LoginPage;
import tools.jackson.databind.JsonNode;
import java.util.HashMap;
import java.util.Map;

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


//        API Testing
        Map<String,Object> user = new HashMap<>();

        user.put("name","sample");
        user.put("email","sample@test.com");
        UserService userService = new UserService();
        Response response = userService.createUser(user);
        ResponseValidator.verifyStatusCode(response,201);
    }
}
