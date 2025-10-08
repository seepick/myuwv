Feature: This is a name for the tests in this feature file

  Background: The steps in this section are executed before every Scenario in that file.
    * def foo = 1234

  Scenario: Each scenario is a test. A file can contain multiple Scenarios.

    # See: https://github.com/Sdaas/hello-karate

    Given def bar = 1234
    Then match foo == bar
