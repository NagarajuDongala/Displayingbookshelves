@Initialize
Feature: Login to Urban Ladder

  Scenario: Login with valid credentials from Excel
    Given I am on the Urban Ladder homepage
    When I perform login using credentials from Excel sheet "LoginCredentials"
    Then I should be logged in successfully
