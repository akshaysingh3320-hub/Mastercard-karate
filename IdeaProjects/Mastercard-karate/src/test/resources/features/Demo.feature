Feature: Create user via public API

  Background:
    * def props = read('classpath:config/dev.json')
    * def baseUrl = props['base.url']
    And print 'Loaded baseUrl =', baseUrl

  @public
  Scenario: Create a new user
    * def requestPayload =
    """
    {
      "name": "Akshay",
      "job": "QA Engineer"
    }
    """
    Given url baseUrl
    And path 'api', 'users'
    And request requestPayload
    When method POST
    Then status 201
    And print 'Response:', response
    And match response.name == 'Akshay'
    And match response.job == 'QA Engineer'

  Scenario: noop
    Given print 'done'

  @public
  Scenario Outline: Create user via public API with multiple inputs user <name> with job <job>
    * def requestPayload =
    """
    {
      "name": "<name>",
      "job": "<job>"
    }
    """
    And path 'api', 'users'
    And request requestPayload
    When method POST
    Then status 201
    And match response.name == "<name>"
    And match response.job == "<job>"

    Examples:
      | name      | job           |
      | Akshay    | QA Engineer   |
      | John      | Developer     |
      | Priya     | Automation QA |
