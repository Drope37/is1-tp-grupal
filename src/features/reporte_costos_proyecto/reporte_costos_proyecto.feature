@pending
Feature: Reporte de costos por proyecto
  Como Gerente de Finanzas
  Quiero consultar un reporte que totalice todos los costos (M.O. y otros) asociados a un proyecto específico
  Para analizar el gasto individual de cada proyecto.

  Scenario: Ver costos de un proyecto
    Dado que el "Proyecto Alpha" tiene $1200 en costos operativos
    Y el "Proyecto Alpha" tiene 10 horas de M.O. "Senior" (costo $60/h) y 20 horas "Junior" (costo $40/h)
    Cuando solicito el reporte de costos para el "Proyecto Alpha"
    Entonces el sistema debe mostrar un costo de M.O. de $1400 ( (10*60) + (20*40) )
    Y debe mostrar un costo operativo de $1200
    Y debe mostrar un costo total de $2600.