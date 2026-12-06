
Feature: Creare postare

  Background:
    Given utilizatorul este logat în aplicație

  Scenario: Creare postare nouă
    When utilizatorul introduce mesajul "Test postare automata"
    And utilizatorul publică postarea
    Then postarea este afișată în feed