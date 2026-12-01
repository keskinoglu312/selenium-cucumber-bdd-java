Feature: Form Authentication

  @Smoke @Regression
  Scenario: Successful login and logout with valid credentials
    Given the user is on the login page
    When the user logs in with username "tomsmith" and password "SuperSecretPassword!"
    Then the user should see the secure area heading "Secure Area"
    And the user logs out and sees "You logged out of the secure area!"

  @Regression
  Scenario Outline: Unsuccessful login with invalid credentials
    Given the user is on the login page
    When the user logs in with username "<username>" and password "<password>"
    Then an authentication error containing "<error>" should appear

    Examples:
      | username   | password             | error                      |
      | wronguser  | SuperSecretPassword! | Your username is invalid!  |
      | tomsmith   | wrongpass            | Your password is invalid!  |
