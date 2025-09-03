Feature: Update User

  @UpdateUser @CRUD
  Scenario: Update User
    Given user sets the payload for user body update
    When user sends patch request to update user
    Then user validates status code and updated user body