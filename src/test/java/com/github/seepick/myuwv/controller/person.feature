  # https://github.com/Sdaas/hello-karate/blob/master/src/test/java/karate/person/create.feature

  Feature: person CRUD endpoints

    Background: manipulate them
      * def foo = 1234

    Scenario: get empty

      Given def bar = 1234
      Then match foo == bar

    # TODO implement me
