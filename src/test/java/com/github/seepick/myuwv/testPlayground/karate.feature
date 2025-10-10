@Sample
Feature: This is a name for the tests in this feature file

  Background: The steps in this section are executed before every Scenario in that file.
    * def foo = 1234
    * def name = 'world'
    * def myJson = { foo: 'bar', baz: [1, 2, 3] }

  Scenario: Each scenario is a test. A file can contain multiple Scenarios.

    # See: https://github.com/Sdaas/hello-karate

    Given def bar = 1234
    # print will log from `com.intuit.karate` [INFO]
    Then print 'bar is:', bar
    And print 'globalVal:', globalVal
    And match foo == bar
    And assert name + bar == 'world1234'

  Scenario: Call include
    # see: https://github.com/karatelabs/karate/blob/master/karate-demo/src/test/java/demo/callfeature/call-feature.feature
    * def result = call read('karate_include.feature') { personId: 1 }
    #    * def res = result.response
    * print 'result:', result

  Scenario: include function
    * call read('karate_def.feature')
    # invoke inline JS function
    * quack()


  Scenario: Call java
    * def Util = Java.type('com.github.seepick.myuwv.testPlayground.KarateTestUtil')
    * def result = Util.sayHelloJava()
    * print result

  Scenario: Java interop
    # see: https://github.com/karatelabs/karate?tab=readme-ov-file#commonly-needed-utilities
    * def getDate =
      """
      function() {
        var SimpleDateFormat = Java.type('java.text.SimpleDateFormat');
        var sdf = new SimpleDateFormat('yyyy/MM/dd');
        var date = new java.util.Date();
        return sdf.format(date);
      }
      """
    * def temp = getDate()
    * print 'date:', temp
  # even more interop possible: https://github.com/karatelabs/karate/issues/398#issuecomment-502540068
