Feature: Booking API Automation
  Scenario: perform complete CRUD operations on a booking


    Given I have valid authentication credentials
    And I have a valid booking details

    When I send a POST request to create a booking
    Then the response status code should be 200
    And the booking Id should be generated


    When I retrieve the booking using the generated ID
    Then the response status code should be 200
    And the retrieved booking should contain the correct firstname

    When I send the PUT request to update the booking
    Then the response status code should be 200
    And the PUT response should contain the updated firstname

    When I send a PATCH request to update the booking firstname
    Then the response status code should be 200
    And the PATCH response should contain the updated firstname

    When I send a DELETE request for booking
    Then the booking should be deleted successfully

    When I retrieve the booking again using the same ID
    Then the booking should no longer exists

