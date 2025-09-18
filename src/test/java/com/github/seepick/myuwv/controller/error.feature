  Feature: checking error responses

    Background:
      * url baseUrl
      * def pingBase = '/persons/repo'

    Scenario: request invalid person

      Given path pingBase
      And header Accept = 'application/json'
      When method GET
      Then status 400
      And match response == {"error":"Person Invalid","message":"artificial throw"}
