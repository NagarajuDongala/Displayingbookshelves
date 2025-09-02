Feature: Category Extraction from Search

  Scenario: Extract product categories after search and save to Excel
    Given I am on the Urban Ladder homepage
    When I search for products and open the category filter
    Then I should extract all available categories and save them to Excel sheet named "SearchCategories"
