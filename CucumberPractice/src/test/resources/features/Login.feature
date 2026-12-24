Feature: Login functionality
  Scenario Outline: Checking multiple login
    Given i will load the url of the loginpage of website
    When i will login through fields with "<username>" and "<password>"

    Examples:
      | username                     | password  |
      | user1@gmail.com              | pass123   |
      | user2@gmail.com              | pass456   |
      | kumartatikonda1119@gmail.com | Kumar143@ |
