@Payment

Feature: Payment Methods Verification
  Verify that all available payment methods in the system are working correctly

  Scenario: Sequentially check payment methods
    Given The user is on the payment page
    When They enter an amount of 3 AZN
    Then Select the card payment method
    And They enter an amount of 5 AZN
    And Select the M10 payment method
    And They enter an amount of 10 AZN
    And Select the BirBank payment method
    And All payment methods have been successfully verified
