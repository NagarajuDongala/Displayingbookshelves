Feature: Filter and extract top 3 bookshelves

  Scenario: Filter bookshelves and save top 3 to Excel
    Given I am on the BookShelves page
    When I set the price filter
    And I select the "Open" storage type
    And I apply the "In Stock Only" filter
    And I extract the top 3 bookshelves
    Then I save the top 3 bookshelves into an Excel sheet named "Top3BookShelves"