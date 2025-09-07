Feature: plays the ping pong game

  Background:
    * url baseUrl
    * def pingBase = '/ping/'

  Scenario: request ping succeeds

    Given path pingBase
    And header Accept = 'application/txt'
    When method GET
    Then status 200
    And match response == 'pong'

  Scenario: invalid content type fails

    Given path pingBase
    And header Accept = 'application/json'
    When method GET
    Then status 406
