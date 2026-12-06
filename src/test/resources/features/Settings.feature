@settings
Feature: Editare First Name si Last Name

  Background:
  Given utilizatorul este logat în aplicație

 Scenario: Modificam first name si last name
   When utilizatorul da click pe Setting din pagina
   And utilizatorul adauga "Mihnea" în campul First Name
   And utilizatorul adauga "QA" în campul Last Name
   And salveaza modificarile
   Then ar trebui să vadă mesajul de confirmare

  Scenario Outline: Modificare date profil

    When utilizatorul da click pe Setting din pagina
    And utilizatorul adauga "<firstName>" în campul First Name
    And utilizatorul adauga "<lastName>" în campul Last Name
    And salveaza modificarile
    Then ar trebui să vadă mesajul de confirmare

    Examples:
      | firstName | lastName |
      | Profile    | QA       |
      | Test      | User     |

  Scenario: Modificare profil folosind Data Table

    When utilizatorul da click pe Setting din pagina
    And utilizatorul completează datele profilului
      | firstName | Mihnea |
      | lastName  | QA     |
    And salveaza modificarile
    Then ar trebui să vadă mesajul de confirmare