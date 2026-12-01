Feature: Web UI Controls & Alerts

  @Regression
  Scenario: Select an option from a standard HTML dropdown
    Given the user opens the dropdown page
    When the user selects "Option 2" from the dropdown
    Then the selected dropdown option should be "Option 2"

  @Regression
  Scenario: Trigger and accept a JavaScript confirmation alert
    Given the user opens the JavaScript alerts page
    When the user accepts the JS Confirm alert
    Then the alert result message should be "You clicked: Ok"
