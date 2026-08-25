package testNGScripts;

import api.responseUtils.ResponseUtils;
import api.responseUtils.ResponseValidator;
import api.services.UserService;
import core.BaseTest;
import core.DataManager;
import core.WebTestBase;
import database.DBUtils;
import database.DBValidator;
import database.QueryManager;
import database.queries.UserQueries;
import io.restassured.response.Response;
import models.LoginData;
import org.testng.annotations.Test;
import pages.LoginPage;
import tools.jackson.databind.JsonNode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoginApplicationTest extends WebTestBase {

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
        int userCreationCount = 5; //How many users to create

//        API Testing
        for(int i=0;i<userCreationCount;i++) {
            Map<String, Object> user = new HashMap<>();

            user.put("name", "sample");
            user.put("email", "sample@test.com");
            String token = "ddfgdfgdfg";
            UserService userService = new UserService();
            Response response = userService.createUser(token, user);

//        Response utils
            String userValue = ResponseUtils.getString(response, "name");
            int id = ResponseUtils.getInt(response, "id");
            Boolean status = ResponseUtils.getBoolean(response, "status");
            int statusCode = ResponseUtils.getStatusCode(response);
            Map<String, Object> dataList = ResponseUtils.getObject(response, "data");
            ResponseValidator.validateEquals(statusCode, 201);
            ResponseValidator.validateEquals(userValue, "sample");

            List<Map<String, Object>> expectedList = null;
            ResponseValidator.validateResponseCode(statusCode, 201);
            ResponseValidator.validateEquals(userValue, expectedList.get(i).get("name")); //If multiple calls are happening, according to the index we fetch expected name from the expectedList
//            We can do the similar to the above line for other values as well
            ResponseValidator.validateDataEquals(dataList, expectedList,i);
        }
        int userId = 1234;
        String DBusername = DBUtils.getSingleValue(QueryManager.getUserById(), userId);
        List<Map<String, Object>> allUsers = DBUtils.getRows(QueryManager.getAllUsers());
        DBValidator.validateRecordExists(QueryManager.getUserById());
        DBValidator.validateEquals(DBusername, "john");
        DBValidator.validateEquals(allUsers.size(), 10);
    }
}
