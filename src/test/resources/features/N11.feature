@smoke
Feature: N11 web saytina gedek

  @anasayfayagit
  Scenario: go N11 web site
    Given User goes homepage
    When HomePage loaded check
    And User find and click login button
    And Login Page loaded check
    And User enter correct UserName and Password
    And User click login button
    And User succesfully log on
    Then  User is on HomePage
    And Operation succesfully ended


@urunekleme
  Scenario: add Product
    Given User goes homepage
    When HomePage loaded check
    And User find and click login button
    And Login Page loaded check
    And User enter correct UserName and Password
    And User click login button
    And User succesfully log on
    Then  User is on HomePage
    And Operation succesfully ended
