Feature: Target Shopping

  Background:
    Given user navigates to the "siteUrl" homepage

  Scenario: Search for laptop using search bar suggestions
    When user types "searchItem" in the search bar
    And clicks on the first search suggestion
    Then the results page should be displayed
    Then the user will see results text contains "searchItem"

  Scenario: Add a product from Toys category to cart and validate cart details
    When user clicks on the "menuItem" menu
    And the user hovers on "subMenuItem" sub menu item and selects "subMenuSelection"
    And user selects "productName" product from the displayed results
    Then the page url should be "productUrl"
    When user clicks on Add to cart
    And navigates to cart page
    Then the user will see products are added to the cart:
      | productName |
    Then user should see the subtotal in the cart page as "subtotal"
    Then user should see expected cart total as "total"
    And user should see item count on cart icon as "cartCount"