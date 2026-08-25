package tests.stepDefinitions;

import core.DataManager;
import database.DBManager;
import database.DBUtils;
import database.DBValidator;
import database.QueryManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.PIMPage;
import tools.jackson.databind.JsonNode;
import org.testng.Assert;

public class OrangeHRMSteps {

    private String firstName;
    private String lastName;
    private String employeeId;

    @Given("user launches OrangeHRM application")
    public void launchAppAndLogin(){
        JsonNode data = DataManager.getTestData("orangehrm.json","admin");
        String user = data.get("username").asString();
        String pass = data.get("password").asString();
        LoginPage loginPage = new LoginPage();
        loginPage.userLogin(user, pass);
    }

    @When("user navigates to PIM and creates an employee")
    public void createEmployee(){
        JsonNode empData = DataManager.getTestData("orangehrm.json","employee");
        long ts = System.currentTimeMillis();
        this.firstName = empData.get("firstName").asString() + ts % 10000;
        this.lastName = empData.get("lastName").asString() + ts % 10000;
        PIMPage pimPage = new PIMPage();
        pimPage.navigateToAddEmployee();
        this.employeeId = pimPage.createEmployeeAndGetId(firstName, lastName);
        if(this.employeeId == null || this.employeeId.isEmpty()){
            try{ Thread.sleep(1000);}catch(Exception ignored){}
            try{
                this.employeeId = pimPage.createEmployeeAndGetId(firstName, lastName);
            }catch(Exception ignored){}
        }
        Assert.assertNotNull(this.employeeId, "Failed to capture employee id from application");
        System.out.println("Thread: " + Thread.currentThread().getId() + " | First Name: " + firstName + " | Last Name: " + lastName + " | Employee ID: " + employeeId);
    }

    @Then("capture employee id and validate the employee exists in database")
    public void validateEmployeeInDB() throws Exception {
        DBManager.initConnection();
        try {

            String query =
                    "SELECT employee_id FROM hs_hr_employee " +
                            "WHERE emp_firstname = ? " +
                            "AND emp_lastname = ? LIMIT 1";

            String dbEmployeeId = DBUtils.getSingleValue(query, firstName, lastName);
            System.out.println("Thread: " + Thread.currentThread().getId() + " | DB Employee ID: " + dbEmployeeId);
            DBValidator.validateEquals(dbEmployeeId, employeeId);
        }
        finally {
            DBManager.closeConnection();
        }
    }
}

