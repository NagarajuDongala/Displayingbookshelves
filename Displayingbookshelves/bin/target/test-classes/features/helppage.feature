Feature: Help Page Search Functionality

  Scenario: Search for delivery estimate in Help section
    Given I am on the Urban Ladder homepage for help page 
    When I navigate to the Help section and search for delivery estimate
    Then I should see the expected delivery information
