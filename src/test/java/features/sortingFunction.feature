Feature: Sorting function

  Scenario: User is able to sort product list by name descending
    Given The user navigates to My Demo App
    When The user clicks sorting icon
    And The user selects sort by name descending
    Then The product list is sorted by name descending

  Scenario: User is able to sort product list by name descending
    Given The user navigates to My Demo App
    When The user clicks sorting icon
    And The user selects sort by cheapest price
    Then The product list is sorted by cheapest price