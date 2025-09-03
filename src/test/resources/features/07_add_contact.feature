Feature: Add Contact

  @ContactCRUD
  Scenario: Add Contact
    Given user sets the payload for contact body
    When user sends post request to create contact
    Then user validates status code and created contact body