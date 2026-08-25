@orangehrm
Feature: OrangeHRM - Create Employee and validate in DB

  Scenario: Login, create employee and validate in MySQL
    Given user launches OrangeHRM application
    When user navigates to PIM and creates an employee
    Then capture employee id and validate the employee exists in database

