Feature: Registro de ingresos por implementación
  Como Gerente de Finanzas
  Quiero registrar los ingresos por implementaciones o customizaciones para un cliente
  Para poder diferenciar si el ingreso es de tipo "Llave en mano" (fixed price) o "Time & Material".

  Scenario: Registrar un ingreso de implementación "Fixed Price"
    Given que estoy registrando un ingreso para el "Proyecto Beta"
    When ingreso un monto de $25000
    And selecciono el tipo de ingreso "Implementación"
    And especifico el subtipo "Llave en mano (fixed price)"
    Then el sistema debe registrar el ingreso de $25000 para el "Proyecto Beta" como "fixed price".

  Scenario: Registrar un ingreso de implementación "Time & Material"
    Given que estoy registrando un ingreso para el "Proyecto Gamma"
    When ingreso un monto de $8000
    And selecciono el tipo de ingreso "Implementación"
    And especifico el subtipo "Time & Material"
    Then el sistema debe registrar el ingreso de $8000 para el "Proyecto Gamma" como "Time & Material".