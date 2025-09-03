Feature: Get User Negative

  @GetUser @CRUD
  Scenario: Get User Negative
    Given user sends get request to get user info
    Then user validates status code and body negative