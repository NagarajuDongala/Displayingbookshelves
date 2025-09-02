Feature: Home page Title Validation

  Scenario: Validate the title of the home page
    Given I am on the Urban Ladder home page for title validation
    Then the page title should contain "Urban Ladder"
	And I capture a screenshot named "HomepageTitle"