Feature: Login to My Demo App

  Scenario: User is able to login to My Demo Apps
    Given The user navigates to My Demo App
    When The user clicks Hamburger button on the top left side
    And The user clicks Log in
    And The user input Username and Password
    And The user clicks Login button
    Then Login successful