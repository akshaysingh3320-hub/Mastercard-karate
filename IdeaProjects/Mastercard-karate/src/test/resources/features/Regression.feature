Feature: Create user via public API with multiple inputs

  Background:
    * def props = read('classpath:config/dev.json')
    * def baseUrl = props['base.url']
    * def baseUrl = 'https://reqres.in'
    * def apiKey = props.apiKey
    Given url baseUrl

  @public
  Scenario Outline: Create user <name> with job <job>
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

  @public
  Scenario Outline: Validate schema of user <userId>
    And path 'api', 'users', <userId>
    When method GET
    Then status 200
    And match response ==
    """
    {
      data: {
        id: '#number',
        email: '#string',
        first_name: '#string',
        last_name: '#string',
        avatar: '#string'
      },
      support: {
        url: '#string',
        text: '#string'
      }
    }
    """

    Examples:
      | userId |
      | 1      |
      | 2      |
      | 3      |


  Scenario Outline: Validate page <pageNo> users count
    And path 'api', 'users'
    And param page = <pageNo>
    When method GET
    Then status 200
    And match response.data == '#[<expectedCount>]'

    Examples:
      | pageNo | expectedCount |
      | 1      | 6             |
      | 2      | 6             |


  Scenario Outline: Update job for user <userId>
    * def requestPayload =
    """
    {
      "name": "<name>",
      "job": "<job>"
    }
    """
    And path 'api', 'users', <userId>
    And request requestPayload
    When method PUT
    Then status 200
    And match response.name == "<name>"
    And match response.job == "<job>"

    Examples:
      | userId | name   | job       |
      | 2      | Akshay | Manager   |
      | 2      | Priya  | Architect |
