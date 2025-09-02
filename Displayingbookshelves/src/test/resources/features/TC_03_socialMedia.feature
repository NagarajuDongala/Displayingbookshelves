Feature: Social Media Redirection Validation

  Scenario: Validate redirection to social media pages and capture titles
    Given I am on the Urban Ladder homepage for social media validation
    When I click on the Facebook icon
    And I click on the Pinterest icon
    And I click on the Instagram icon
    Then the Facebook page title should contain "Urban Ladder | Facebook"
    And the Pinterest page title should contain "Urban Ladder (urbanladder) - Profile | Pinterest"
    And the Instagram page title should contain "Instagram"
