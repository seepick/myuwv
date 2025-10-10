@ignore
Feature: the personId is expected to be set as a call arg

  Scenario:
    * print 'karate_include is running with personId:', personId
    Given url baseUrl
    And path 'person/'+ personId
#    And request { name: '#(personId)' }
    When method get
#    Then status 200

#    * def time = responseCookies.time.value
#    * def xxx = response

  Scenario:
    # in-line js function
    * def quack = function() { karate.log('quack!') }
    #* def greet = read('greet.js')
    #* def login = read('login.feature')
