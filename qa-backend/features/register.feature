Feature: Register API CRUD Operations

  Scenario: Create a new register
    Given the API endpoint is "http://localhost:8080/api/registers"
    When I send a POST request with body:
      """
      {
        "name": "John Doe",
        "email": "john.doe@example.com",
        "password": "password123"
      }
      """
    Then the response status code should be 201
    And the response should contain "id"
    And the response should contain "name" with value "John Doe"
    And the response should contain "email" with value "john.doe@example.com"

  Scenario: Get all registers
    Given the API endpoint is "http://localhost:8080/api/registers"
    When I send a GET request
    Then the response status code should be 200
    And the response should be an array
    And the array should contain at least one item with "name" as "John Doe"

  Scenario: Get a register by ID
    Given the API endpoint is "http://localhost:8080/api/registers"
    And I have a register with name "Jane Doe", email "jane.doe@example.com", and password "securepassword"
    When I send a GET request to "/{id}" with the created register ID
    Then the response status code should be 200
    And the response should contain "name" with value "Jane Doe"
    And the response should contain "email" with value "jane.doe@example.com"

  Scenario: Update an existing register
    Given the API endpoint is "http://localhost:8080/api/registers"
    And I have a register with name "Peter Pan", email "peter.pan@example.com", and password "neverland"
    When I send a PUT request to "/{id}" with the created register ID and body:
      """
      {
        "name": "Peter Parker",
        "email": "peter.parker@example.com",
        "password": "spiderman"
      }
      """
    Then the response status code should be 200
    And the response should contain "name" with value "Peter Parker"
    And the response should contain "email" with value "peter.parker@example.com"

  Scenario: Delete a register
    Given the API endpoint is "http://localhost:8080/api/registers"
    And I have a register with name "Alice Wonderland", email "alice.w@example.com", and password "rabbitHole"
    When I send a DELETE request to "/{id}" with the created register ID
    Then the response status code should be 204

  Scenario: Attempt to get a non-existent register
    Given the API endpoint is "http://localhost:8080/api/registers"
    When I send a GET request to "/nonexistentid123"
    Then the response status code should be 404

  Scenario: Attempt to update a non-existent register
    Given the API endpoint is "http://localhost:8080/api/registers"
    When I send a PUT request to "/nonexistentid123" with body:
      """
      {
        "name": "Non Existent",
        "email": "non.existent@example.com",
        "password": "password"
      }
      """
    Then the response status code should be 404

  Scenario: Attempt to delete a non-existent register
    Given the API endpoint is "http://localhost:8080/api/registers"
    When I send a DELETE request to "/nonexistentid123"
    Then the response status code should be 204