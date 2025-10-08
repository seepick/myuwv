# https://github.com/Sdaas/hello-karate/blob/master/src/test/java/karate/person/create.feature
Feature: test the person endpoints

  Background:
    * url baseUrl
    * def personAPi = '/person/'

  Scenario: get all

    Given path personAPi
    When method GET
    Then status 200
