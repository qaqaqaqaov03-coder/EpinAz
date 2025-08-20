@Search
  Feature: Search function

    Scenario: Search any product
      Given The user is on the homepage
      When  The User clicks on search bar and user types "tiktok jeton" instead of search
      Then Click on the product that appears in the search results
      And 350 jeton product click

