Feature: User lookup

  Background:
    * def Users = Java.type('com.github.seepick.myuwv.karateUserPoc.Users')

  Scenario: Find and print users' tokens as defined users.csv
    Given def userAdminAmsterdam = Users.find().withRole('ADMIN').withOffice('Amsterdam').get()
    And def userOther = Users.find().withOtherOfficeThan(userAdminAmsterdam).get()
    Then print 'token:', userAdminAmsterdam.token()
    And print 'token of other', userOther.token()
