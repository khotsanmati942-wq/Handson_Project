Feature: Register

  Scenario Outline: Successful register
    Given I navigate to landing page
    And I click on account link
    And I enter the Username
    And I enter the Email ID of user "<Email_ID>"
    And I enter the user Password
    And I click on Register Button

    Examples:
      | Email_ID      |
      | R.R@GMAIL.COM |