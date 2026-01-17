Feature: User API Validation

  Scenario: Get user details
    Given user API is available
    When I fetch user details
    Then response status should be 200
