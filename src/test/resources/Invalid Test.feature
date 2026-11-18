Feature: Negative Testing
  :

    Scenario: Verify authentication with invalid credentials

      Given I have invalid authentication credentials
      Then the authentication response should indicate bad credentials

    Scenario: Verify retrieving a booking with an invalid ID
      When I retrieve a booking using non-existent ID
      Then the booking should not be found
