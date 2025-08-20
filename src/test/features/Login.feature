@Login
Feature: Login function

  Scenario Outline: Successful login with valid credentials
    Given The user navigates to the homepage
    When The user clicks on the login button
    Then The user enters "<email>" and "<password>"
    And Clicks on the Daxil ol button
    And Click and close the message shown by the admin
    And Go to homepage click

    Examples:
      | email                  | password |
      | qaqaqaqaov03@gmail.com | Test2025 |