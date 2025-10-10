  # https://github.com/Sdaas/hello-karate/blob/master/src/test/java/karate/person/create.feature
  Feature: test the person endpoints

    Background:
      * url baseUrl
      * def personAPI = '/person/'

    Scenario: get all

      Given path personAPI
      When method GET
      Then status 200

    Scenario: get unknown

      Given path personAPI + '42'
      When method GET
      Then status 404

    Scenario: create new

      Given path personAPI
      And header Content-Type = 'application/json'
      And request { name: 'John', age: 42 }
      When method POST
      Then status 200
      And match response == { id: 1, name: 'John', age: 42 }

    @ignore
      # TODO need to enable bean validation first
    Scenario: create invalid person

      Given path personAPI
      And header Content-Type = 'application/json'
      And request { name: 'John', age: -1 }
      When method POST
      Then status 400
      And match response == {"error":"Person Invalid","message":"artificial throw"}
