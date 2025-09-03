Feature: Get Contact

  //@ContactCRUD
  Scenario: Get Contact
    Given user sends get request to get add user info
    Then user validates status code and contact body