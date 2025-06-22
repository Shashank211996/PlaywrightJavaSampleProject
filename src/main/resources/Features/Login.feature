Feature: Login Feature

  @test1
  Scenario: Login to the facebook
    Given Navigate to the application
    Then I enter "Shashank@gmail.com" value in "Username" in "login" page
    Then I enter "Shashank@gmail.com" value in "Password" in "login" page
    Then click on "LogginButton" in "login" page
