package testNGScripts;

import api.responseUtils.ResponseUtils;
import api.responseUtils.ResponseValidator;
import api.services.EmployeeService;
import core.DataManager;
import core.WebTestBase;
import core.context.ContextKey;
import core.context.TestContext;
import core.context.TestContextManager;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pages.LoginPage;
import tools.jackson.databind.JsonNode;

public class CreateEmployeeAPITest extends WebTestBase {
    private EmployeeService employeeService;
    private TestContext testContext;

    private void initializeServices() {
        if (employeeService == null) {
            employeeService = new EmployeeService();
            testContext = TestContextManager.getContext();
        }
    }

    @Test(description = "Create an Employee via API", priority = 1)
    public void createEmployeeViaAPI() {
        initializeServices();
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        JsonNode authData = DataManager.getTestData("orangehrm.json", "admin");
        String username = authData.get("username").asString();
        String password = authData.get("password").asString();
        loginPage.userLogin(username, password);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        java.util.Map<String, String> sessionCookies = loginPage.getSessionCookies();
        if (sessionCookies == null || sessionCookies.isEmpty()) {
            System.out.println("Warning: No cookies found in browser");
        } else {
            String cookieHeader = loginPage.buildCookieHeader(sessionCookies);
            ResponseValidator.validateNotNull(cookieHeader);
            testContext.storeData(ContextKey.TOKEN, cookieHeader);
        }
        String token = testContext.getStoredData(ContextKey.TOKEN);
        System.out.println("Using Token: " + token);
        JsonNode employeeData = DataManager.getTestData("employee.json", "createEmployee");
        Response createResponse = employeeService.createEmployee(token, employeeData);
        int statusCode = ResponseUtils.getStatusCode(createResponse);
        System.out.println("Create Employee Response Status Code: " + statusCode);
        System.out.println("Create Employee Response Body: " + ResponseUtils.prettyPrint(createResponse));
        ResponseValidator.validateResponseCode(statusCode, 200);
    }
}