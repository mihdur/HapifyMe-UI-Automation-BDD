Feature: Autentificarea în HapifyMe

  Background:
    Given utilizatorul deschide pagina de login

  @valid
  Scenario: Login cu succes folosind credențiale valide
    Given utilizatorul deschide pagina de login
    When utilizatorul se autentifică folosind credențiale valide
    Then utilizatorul ar trebui să fie redirecționat către homepage

  @invalid
  Scenario Outline: Login eșuat cu date invalide
    When utilizatorul introduce emailul "<email>"
    And utilizatorul introduce parola "<password>"
    And utilizatorul apasă butonul de login
    Then utilizatorul ar trebui să vadă un mesaj de eroare "<error_message>"

    Examples:
      | email                    | password       | error_message                   |
      | user.inexistent@test.com | parola123      | Email or password was incorrect |
      | george.datcu@hotmail.com | gresita123     | Email or password was incorrect |