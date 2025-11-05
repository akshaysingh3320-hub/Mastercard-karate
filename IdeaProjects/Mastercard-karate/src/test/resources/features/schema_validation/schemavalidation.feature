Feature: Create user via Reqres API and validate with external JSON

  Background:
    * def baseUrl = 'https://reqres.in/api'

  Scenario: Create a new user and validate response with external JSON
    * def requestPayload =
    """
    {
      "name": "Akshay",
      "job": "QA Engineer"
    }
    """
    Given url baseUrl
    And path 'users'
    And request requestPayload
    When method POST
    Then status 201
    * def expectedResponse = read('classpath:schema_validation/expected-user.json')
    And match response == expectedResponse
    And print 'Validated Response:', response
