Feature: Public API tests with API key from external JSON

  Background:
    * def config = read('classpath:schema_validation/endpoints.json')

  @weather
  Scenario: Get weather for London
    * def weather = config.openWeather
    Given url weather.baseUrl
    And path weather.endpoints.weather
    And param q = 'London'
    And param appid = weather.apiKey   # API key in query param
    When method GET
    Then status 200
    And print 'Weather API Response:', response
    And match response.name == 'London'

  @catapi
  Scenario: Get a random cat image
    * def catApi = config.catApi
    Given url catApi.baseUrl
    And path catApi.endpoints.search
    And header x-api-key = catApi.apiKey   # API key in header
    When method GET
    Then status 200
    And print 'Cat API Response:', response
    And match response[0].url contains 'https'
