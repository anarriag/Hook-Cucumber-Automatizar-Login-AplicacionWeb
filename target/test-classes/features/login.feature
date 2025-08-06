Feature: Login

  Scenario: Inicio de sesion valido
    Given el usuario esta en la pagina de login
    When ingresa "admin" y "admin123"
    Then se muestra la pantalla principal