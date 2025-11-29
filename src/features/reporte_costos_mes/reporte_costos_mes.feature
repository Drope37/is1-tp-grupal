Feature: Reporte de costos mensuales
  Como Gerente de Finanzas
  Quiero consultar un reporte de costos consolidados por mes
  Para evaluar el flujo de egresos de la compañía en un período determinado.

  Scenario: Ver costos del mes
    Given que en "Octubre 2025" el "Proyecto Alpha" tuvo $2600 de costos
    And el "Proyecto Beta" tuvo $4000 de costos
    When solicito el reporte de costos para el mes "Octubre 2025"
    Then el sistema debe mostrar un costo total consolidado de $6600 para ese mes.