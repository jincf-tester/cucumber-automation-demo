Feature: Login Functionality

  Scenario Outline: Login with credentials
    Given the user is on the login page
    When the user enters the "<username>" and "<password>"
    And clicks on the submit button
    Then the user should see the "<result>"
    Examples:
      | username | password    | result                 |
      | student  | Password123 | logged-in-successfully |
      | student  | Password124 | practice-test-login    |
