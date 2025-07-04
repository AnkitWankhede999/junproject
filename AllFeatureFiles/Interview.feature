Feature: Test Cogmento application

  @LoginPage
  Scenario: Test cogmento Login functionality
    Given user on cogmento Login page
    When user enter the valid username and password and click on login
