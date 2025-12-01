@pending
Feature: Registro de ingresos por implementación
  Como Gerente de Finanzas
  Quiero registrar los ingresos por implementaciones o customizaciones para un cliente
  Para poder diferenciar si el ingreso es de tipo "Llave en mano" (fixed price) o "Time & Material".

  Scenario: Registrar un ingreso de implementación "Fixed Price"
    Dado que estoy registrando un ingreso para el "Proyecto Beta"
    Cuando ingreso un monto de $25000
    Y selecciono el tipo de ingreso "Implementación"
    Y especifico el subtipo "Llave en mano (fixed price)"
    Entonces el sistema debe registrar el ingreso de $25000 para el "Proyecto Beta" como "fixed price".

  Scenario: Registrar un ingreso de implementación "Time & Material"
    Dado que estoy registrando un ingreso para el "Proyecto Gamma"
    Cuando ingreso un monto de $8000
    Y selecciono el tipo de ingreso "Implementación"
    Y especifico el subtipo "Time & Material"
    Entonces el sistema debe registrar el ingreso de $8000 para el "Proyecto Gamma" como "Time & Material".