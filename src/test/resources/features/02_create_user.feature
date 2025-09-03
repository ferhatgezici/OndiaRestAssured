
Feature: Create User

  @CreateUser @CRUD
  Scenario: Create User
    Given user sets the payload for user body
    When user sends post request to create user
    Then user validates status code and created user body