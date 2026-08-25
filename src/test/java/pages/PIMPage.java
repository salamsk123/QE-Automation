package pages;

import core.context.ContextKey;
import core.context.TestContext;
import core.context.TestContextManager;
import org.openqa.selenium.By;

public class PIMPage extends BasePage {
    private By pimMenu = By.xpath("//a[contains(.,'PIM')]");
    private By addEmployeeMenu = By.xpath("//a[contains(.,'Add Employee')]");
    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By saveButton = By.xpath("//button[@type='submit']");
    private By personalDetailsHeader = By.xpath("//h6[contains(.,'Personal Details')]");
    private By employeeIdField = By.xpath("//label[contains(.,'Employee Id')]/following::input[1]");
    TestContext testContext = TestContextManager.getContext();
    public void navigateToAddEmployee(){
        elementActions.clickElement(pimMenu);
        elementActions.clickElement(addEmployeeMenu);
    }

    public String createEmployeeAndGetId(String firstName, String lastName) {
        elementActions.enterText(firstNameField, firstName);
        elementActions.enterText(lastNameField, lastName);
        String empId = null;
        try{
            empId = elementActions.getAttribute(employeeIdField, "value");
        }catch (Exception e){
            e.printStackTrace();
        }
        elementActions.clickElement(saveButton);
        System.out.println("Created employee: " + firstName + " " + lastName + " with ID: " + empId);
        try {
            Thread.sleep(10000);
        }catch (Exception e){
            e.printStackTrace();
        }
        testContext.storeData(ContextKey.EMPLOYEE_ID, empId);
        return empId;
    }

    public boolean isEmployeeAdded(String fullName){
        try{
            return elementActions.getElementText(personalDetailsHeader).contains("Personal Details") || elementActions.getElementText(By.xpath("//*[@class='employee-image']")).contains(fullName);
        }catch(Exception e){
            return false;
        }
    }
}

