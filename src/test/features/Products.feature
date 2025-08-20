@Products
Feature: Products navigation

  Scenario: Navigate to products and view Amazon Prime Video
    Given The user is on the homepage
    When The user clicks on Məhsullar menu
    Then The user looks at ChatGPT product
    And User navigates back
    And  The user views Amazon Prime Video product
