@pending
Feature: Reporte de rentabilidad del proyecto
  Como Gerente de Finanzas
  Quiero consultar un reporte que compare los ingresos totales contra los egresos totales de un proyecto
  Para poder determinar si dicho proyecto es rentable o no.

  Scenario: Ver rentabilidad de un proyecto rentable
    Dado que el "Proyecto Beta" tiene ingresos totales por $25000
    Y el "Proyecto Beta" tiene costos totales por $18000
    Cuando solicito el reporte de rentabilidad del "Proyecto Beta"
    Entonces el sistema debe mostrar un ingreso de $25000
    Y debe mostrar un egreso de $18000
    Y debe mostrar una rentabilidad positiva de $7000
    Y debe indicar que el proyecto "es rentable".

  Scenario: Ver rentabilidad de un proyecto no rentable
    Dado que el "Proyecto Gamma" tiene ingresos totales por $8000
    Y el "Proyecto Gamma" tiene costos totales por $9500
    Cuando solicito el reporte de rentabilidad del "Proyecto Gamma"
    Entonces el sistema debe mostrar un ingreso de $8000
    Y debe mostrar un egreso de $9500
    Y debe mostrar una rentabilidad negativa de -$1500
    Y debe indicar que el proyecto "no es rentable".