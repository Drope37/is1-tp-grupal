Feature: Configuración de costos de mano de obra
  Como Gerente de Finanzas
  Quiero registrar las tarifas de costo por hora para cada nivel de seniority (ej. Junior, Semi-Senior, Senior)
  Para poder asociarles un período de vigencia (fecha desde/hasta) y así evitar la carga manual repetitiva y asegurar que los cálculos de costos usen siempre los valores correctos.

  Scenario: Registrar una nueva tarifa de costo por seniority
    Given que estoy en la sección de "Configuración de Costos"
    When ingreso una tarifa de $50 para el seniority "Semi-Senior"
    And establezco la vigencia desde "01/11/2025" hasta "31/10/2026"
    Then el sistema debe guardar la nueva tarifa de "Semi-Senior" con su período de vigencia.

  Scenario: La tarifa de costo vence
    Given que existe una tarifa de $40 para "Junior" con vigencia hasta "31/10/2025"
    When el sistema calcula el costo de un proyecto el "01/11/2025"
    Then no debe utilizar la tarifa de $40 para los "Junior"
    And debe alertar que falta una tarifa vigente.