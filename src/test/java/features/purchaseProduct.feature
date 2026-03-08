Feature: Purchase product

  Scenario: Purchse a product until issued
    Given The user navigates to My Demo App
    When The user clicks Hamburger button on the top left side
    And The user clicks Log in
    And The user input Username and Password
    And The user clicks Login button
    And Product List Page is displayed
    And The user selects product
    And Product Details page is displayed
    And The user selects blue color
    And The user clicks add quantity
    And The user clicks add to cart button
    And The user clicks Cart menu
    And Cart Page is displayed
    And The user clicks Proceed To Checkout button
    And Checkout Page is displayed
    And The user input Shipping Address
    And The user clicks Continue to Payment button
    And Payment Page is displayed
    And The user input Payment Details
    And The user clicks Review Order button
    And Review Order Page is displayed
    And The user clicks Place Order button
    And Issuance Page is displayed
    Then Purchase successful
