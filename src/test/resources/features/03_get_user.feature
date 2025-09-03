Feature: Get User

  @GetUser @CRUD
  Scenario: Get User
    Given user sends get request to get user info
    Then user validates status code and user info