@search
Feature: Căutare utilizatori

  Background:
    Given utilizatorul este logat în aplicație

  @regression @search
  Scenario: Căutare după nume
    When utilizatorul caută "Viola" în bara de navigare
    And ar trebui să vadă o listă de rezultate care conține "Viola"
    Then utilizatorul acceseaza profilul