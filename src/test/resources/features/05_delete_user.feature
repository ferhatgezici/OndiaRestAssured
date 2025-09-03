Feature: Delete User

  @DeleteUser @CRUD
  Scenario: Delete User
    When user sends delete request to delete user
    Then user validates status code and deleted user