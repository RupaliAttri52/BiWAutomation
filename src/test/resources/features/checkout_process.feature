Feature: Order Checkout Process
  As a customer, I want to register, logs in,
  add a product to my cart and complete the checkout
  so that I can place an order successfully and verify the order details

  Scenario: Register a new user
    Given the user launches the nopCommerce website
    When the user completes the registration steps
    Then a new account should be created successfully
    #scenario2
    Given the user is a returning customer
    When the user logs in using newly created credentials
    And adds a product to the shopping cart
    Then validate the product is appearing in the cart
    #scenario3
    And the user has a product in the cart
    When the user proceeds to checkout and completes the checkout process
    Then user fills in the order details
    And validate the order details should be displayed on the confirmation page
