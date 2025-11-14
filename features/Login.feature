Feature: Login

  Scenario: Successful login with valid credentials

    Given User launch chrome browser
    When User open URL "https://opensource-demo.orangehrmlive.com"
    And User enters Email as "Admin" and Password as "admin123"
    And Click on Login
    Then Page Title should be "OrangeHRM"
