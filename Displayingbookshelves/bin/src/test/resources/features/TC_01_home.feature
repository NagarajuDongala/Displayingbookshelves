Feature: Homepage Navigation

  Scenario: Navigate to Bookshelves section from homepage
    Given I am on the Urban Ladder homepage
    When I click on the Bookshelves section
    Then I should see the Bookshelves page with title containing "Bookshelves"
