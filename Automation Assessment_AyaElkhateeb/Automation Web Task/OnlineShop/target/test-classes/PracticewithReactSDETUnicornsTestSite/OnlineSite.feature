Feature: End to End Cycle on the Online Shop

  @testcase1
  Scenario: Sign up for the online shop
    Given That the user click on the register icon
    When The user fill all required data on the registration page
    Then The user account will be created successfully


  @testcase2
  Scenario: Login to the System and purchase Products
    Given That the user click on the Login Option
    When The user fill Email and Password Correctly
    Then The user will navigate to the home page successfully
    And The user Click on Keyboards in categories in home page
    And Click On Apply
    Then The Keyboard Products are appear
    And Click on product Logitech Wireless Keyboard
    Then Validate that product cart is empty
    And Click on Add to Cart
    And Click on Products tab in header
    And Click on Laptop in categories in home page
    And Click On Apply
    And choose product name Dell Chromebook
    And Click on Add to Cart
    Then Validate that two products which include (title and Price) are successfully added in cart
    Then Validate that total amount is calculated correctly

