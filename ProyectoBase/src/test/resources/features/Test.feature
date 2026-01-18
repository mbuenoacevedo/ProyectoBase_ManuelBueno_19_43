Feature: Login en SauceDemo
  Como usuario de la tienda
  Quiero ingresar mis credenciales
  Para poder realizar mis compras

  Background:
    Given que el usuario esta en la pagina de login de SauceDemo

  @LoginExitoso
  Scenario: Inicio de sesion exitoso
    When el usuario ingresa el nombre de usuario "standard_user"
    And el usuario ingresa la contrasena "secret_sauce"
    And hace clic en el boton de login
    Then deberia ser redirigido a la pagina de productos
    And el encabezado debe decir "Products"

  @LoginFallido
  Scenario: Intento de login con usuario bloqueado
    When el usuario ingresa el nombre de usuario "locked_out_user"
    And el usuario ingresa la contrasena "secret_sauce"
    And hace clic en el boton de login
    Then deberia ver el mensaje de error "Epic sadface: Sorry, this user has been locked out."