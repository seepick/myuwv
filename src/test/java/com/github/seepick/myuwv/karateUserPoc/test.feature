Feature: User lookup

  Background:
    * def Users = Java.type('com.github.seepick.myuwv.karateUserPoc.Users')

  Scenario: Get and print user
    Given def userAdminAmsterdam = Users.get().withRole('ADMIN').withOffice('Amsterdam').end()
    And def userOther = Users.get().withOtherOfficeThan(userAdminAmsterdam).end()
    Then print 'token:', userAdminAmsterdam.token()
    And print 'token of other', userOther.token()
