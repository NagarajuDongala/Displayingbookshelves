Feature: Study Chair Extraction

  Scenario: Extract top 3 study chairs and save to Excel
    Given I am on the Urban Ladder homepage
    When I navigate to the Study Chairs section
    Then I should extract the top 3 study chairs and save them to Excel sheet named "TopStudyChairs"
