Feature: Calcular costo por proyecto
  Como Gerente de Finanzas
  Quiero calcular los costos anuales por proyecto
  Para poder verificar que la calculadora integra horas y tarifas correctamente

  Scenario: Calcular costos anuales y validar total de un proyecto
    Dado que obtengo los proyectos disponibles
    Cuando calculo los costos anuales para el año 2025
    Entonces debe existir al menos un costo calculado y el costo total del proyecto con id "project-1" debe ser mayor o igual a 0.0