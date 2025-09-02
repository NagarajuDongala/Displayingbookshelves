Feature: Find Store Locations

  Scenario: Extract store locations and save to Excel
    Given I am on the Urban Ladder homepage for store location
    When I navigate to the Find a Store section
    Then I should extract all store locations and save them to Excel sheet named "StoreLocations"
