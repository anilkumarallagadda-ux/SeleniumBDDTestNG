Feature: Login page Automation of SauceDemo App

  Scenario Outline: Verify login is successfully with valid credentials
    Given User is on login page
    When User enters the valid "<username>" and "<password>"
    And Clicks on login button
    Then User is navigated to Home Page and cart should be displayed

    Examples:

    | username  | password  |
    |standard_user | secret_sauce |
#    |problem_user | secret_sauce |
#    |visual_user | secret_sauce |
#    |error_user | secret_sauce |

