Feature: API Tests - Generated from Swagger

  Background:
    * url 'http://localhost:9253'
    * header Content-Type = 'application/json'

  # ------------------ home-controller ------------------
  Scenario: GET / - Home endpoint
    Given path ''
    When method GET
    Then status 200
    # Adjust this check to match your actual response
    And match response contains 'Welcome'

  # ------------------ user-controller ------------------
  Scenario: GET /users/{id} - Existing user
    Given path 'users', 1
    When method GET
    Then status 200
    And match response.id == 1
    And match response.name == 'John Doe'
    And match response.email == 'john@example.com'

  Scenario: GET /users/{id} - Not found
    Given path 'users', 999
    When method GET
    Then status 404

  Scenario: PUT /users/{id} - Update existing user
    Given path 'users', 1
    And request { name: 'Updated Name', email: 'updated@example.com' }
    When method PUT
    Then status 200
    And match response.name == 'Updated Name'
    And match response.email == 'updated@example.com'

  Scenario: DELETE /users/{id} - Delete existing user
    Given path 'users', 1
    When method DELETE
    Then status 204

  Scenario: GET /users - List all users
    Given path 'users'
    When method GET
    Then status 200
    And match each response[*].id != null
    And match each response[*].name != null
    And match each response[*].email != null

  Scenario: POST /users - Create a new user
    Given path 'users'
    And request { name: 'Jane Doe', email: 'jane@example.com' }
    When method POST
    Then status 201
    And match response.id != null
    And match response.name == 'Jane Doe'
    And match response.email == 'jane@example.com'
