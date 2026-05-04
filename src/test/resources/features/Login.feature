Feature: Login Test

  @smoke
  Scenario Outline: Login with multiple users
    Given user is on login page
    When user enters username "<username>" and password "<password>"
    Then user should be logged in

    Examples:
      | username | password |
      | tomsmith    | SuperSecretPassword!    |


    @regression
  Scenario: Invalid login
    Given user is on login page
    When user enters username "wrong" and password "wrong"
    Then user should see error message