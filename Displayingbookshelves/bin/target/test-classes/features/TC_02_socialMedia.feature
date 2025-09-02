Feature: Social Media Redirection

  Scenario: Validate Facebook redirection
    Given I am on the Urban Ladder homepage
    When I click on the Facebook icon
    Then I should capture the Facebook page title

  Scenario: Validate Pinterest redirection
    Given I am on the Urban Ladder homepage
    When I click on the Pinterest icon
    Then I should capture the Pinterest page title

  Scenario: Validate Instagram redirection
    Given I am on the Urban Ladder homepage
    When I click on the Instagram icon
    Then I should capture the Instagram page title
