@NdosiTestAutomation @InventoryOrder
Feature: Inventory product order journey

  Scenario: User successfully orders a laptop and validates invoice
    Given the user is on the Ndosi Automation homepage
    When the user navigates to the login page
    And the user logs in with valid credentials
#    Then the dashboard should be displayed
#
#    When the user opens the Learn menu
#    And the user clicks Learning Materials
#    When the user opens Web Automation Advance
#    Then the inventory form should be displayed
#
#    When the user completes the inventory form using Excel data
#    Then the subtotal should be calculated correctly before proceeding
#
#    When the user reviews the order
#    Then the discount should be applied correctly
#    And the total should include the discount
#    When the user adds the product to cart
#
#    And the grand total should match the discounted total
#    And the user places the order
#    Then the order should be successful
#    When the user opens the invoice
