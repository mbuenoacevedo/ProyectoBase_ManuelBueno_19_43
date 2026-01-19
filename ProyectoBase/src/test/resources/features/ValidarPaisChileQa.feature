Feature: Validar Pais Chile
  Como usuario de la plataforma de QANova
  Quiero ingresar a dicha plataforma
  Para validar que el perfil sea pais Chile

  Background:
    Given ingreso a la url "https://lms.novalearning.cl/"

  @Prueba
  Scenario: Validar Chile
    When presiono el boton de log in
    And ingreso el email "qa.mysqltest01@qanova.cl"
    And ingreso el password "QA.mysqltest01"
    And presiono el boton log in
    And hago clic en el dropdown de QA
    And selecciono la opcion perfil
    Then valido que me encuentro en la pagina del perfil
    And valido que el pais sea "Chile"