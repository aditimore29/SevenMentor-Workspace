Feature: Login feature

@123
Scenario: Successful login
    Given User Opens the browser
    And User launch portal of neostox with url "https://neostox.com"
    When User add the phone number as "801065443" & click on signin button
    And User add the password as "1234" & click on signin button
    Then Handle the Popups
    And capture the pageTitle of dashboard page
    And click on the logout button