Feature: Reporte de costos por proyecto
  Como Gerente de Finanzas
  Quiero consultar un reporte que totalice todos los costos (M.O. y otros) asociados a un proyecto específico
  Para analizar el gasto individual de cada proyecto.

  Scenario: Ver costos de un proyecto
    Given que el "Proyecto Alpha" tiene $1200 en costos operativos
    And el "Proyecto Alpha" tiene 10 horas de M.O. "Senior" (costo $60/h) y 20 horas "Junior" (costo $40/h)
    When solicito el reporte de costos para el "Proyecto Alpha"
    Then el sistema debe mostrar un costo de M.O. de $1400 ( (10*60) + (20*40) )
    And debe mostrar un costo operativo de $1200
    And debe mostrar un costo total de $2600.