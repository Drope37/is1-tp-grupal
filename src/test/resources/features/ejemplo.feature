Feature: Ejemplo de ejecución Cucumber
  Para verificar la integración con Gradle y JUnit Platform
  Como desarrollador
  Quiero ejecutar un escenario simple

  Scenario: Escenario de prueba básico
    Given un valor inicial igual a 5
    When incremento el valor en 3
    Then el valor resultante debe ser 8
