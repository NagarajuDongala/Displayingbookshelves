Feature: Wishlist and Checkout Flow

  Scenario: Add a product to wishlist and proceed to checkout
    Given I am on the Urban Ladder homepage for wishlist
    When I search for a product and add it to the wishlist
    Then I should validate the wishlist and proceed to checkout
