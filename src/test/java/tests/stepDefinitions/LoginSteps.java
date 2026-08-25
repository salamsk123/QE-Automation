package tests.stepDefinitions;

import core.DataManager;
import core.context.ContextKey;
import core.context.TestContext;
import core.context.TestContextManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import models.LoginData;
import pages.LoginPage;
import tools.jackson.databind.JsonNode;

public class LoginSteps {
    TestContext testContext = TestContextManager.getContext();
    @Given("user launches application tries Login")
    public void launchApp(){
        JsonNode data = DataManager.getTestData("login.json","validUser");
        String userName = data.get("username").asString();
        String passWord = data.get("password").asString();
        testContext.storeData(ContextKey.USERNAME,userName); //Set the username in memory
        String username = testContext.getStoredData(ContextKey.USERNAME); //Get the username from memory. I just wrote this line just for demo, you can directly use userName in below line. You can use this in any scenario of this test case by declaring this variable globally
        testContext.storeData(ContextKey.PASSWORD,passWord); //Set the password in memory
        String password = testContext.getStoredData(ContextKey.PASSWORD); //Get the username from memory. I just wrote this line just for demo, you can directly use userName in below line. You can use this in any scenario of this test case by declaring this variable globally
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin(username, password); //Instead of username I can directly use userName, this is just for demo
    }

    @Then("user logs in as {string} for Data Driven Test")
    public void login(String userType){
        LoginData data = DataManager.getPojoData("login.json",userType,LoginData.class);
        LoginPage loginPage = new LoginPage();
        testContext.storeData(ContextKey.USERNAME,data.getUsername()); //Set the username in memory
        String username = testContext.getStoredData(ContextKey.USERNAME); //Get the username from memory. I just wrote this line just for demo, you can directly use userName in below line. You can use this in any scenario of this test case by declaring this variable globally
        testContext.storeData(ContextKey.PASSWORD,data.getPassword()); //Set the password in memory
        String password = testContext.getStoredData(ContextKey.PASSWORD); //Get the username from memory. I just wrote this line just for demo, you can directly use userName in below line. You can use this in any scenario of this test case by declaring this variable globally
        loginPage.userLogin(username,password);
    }
}
