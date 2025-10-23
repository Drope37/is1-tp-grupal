Feature: Reporte de rentabilidad del proyecto
  Como Gerente de Finanzas
  Quiero consultar un reporte que compare los ingresos totales contra los egresos totales de un proyecto
  Para poder determinar si dicho proyecto es rentable o no.

  Scenario: Ver rentabilidad de un proyecto rentable
    Given que el "Proyecto Beta" tiene ingresos totales por $25000
    And el "Proyecto Beta" tiene costos totales por $18000
    When solicito el reporte de rentabilidad del "Proyecto Beta"
    Then el sistema debe mostrar un ingreso de $25000
    And debe mostrar un egreso de $18000
    And debe mostrar una rentabilidad positiva de $7000
    And debe indicar que el proyecto "es rentable".

  Scenario: Ver rentabilidad de un proyecto no rentable
    Given que el "Proyecto Gamma" tiene ingresos totales por $8000
    And el "Proyecto Gamma" tiene costos totales por $9500
    When solicito el reporte de rentabilidad del "Proyecto Gamma"
    Then el sistema debe mostrar un ingreso de $8000
    And debe mostrar un egreso de $9500
    And debe mostrar una rentabilidad negativa de -$1500
    And debe indicar que el proyecto "no es rentable".