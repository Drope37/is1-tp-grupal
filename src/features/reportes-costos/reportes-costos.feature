Feature: Reportes de costos y rentabilidad
  Como Gerente de Finanzas
  Quiero consultar reportes de costos e ingresos consolidados por proyecto y por mes
  Para evaluar la rentabilidad y tomar decisiones estratégicas

  Scenario: Generación de reporte mensual de costos
    Given que existen proyectos con ingresos y egresos registrados
    When el gerente solicita un reporte de costos del mes actual
    Then el sistema muestra un resumen con los costos totales y la rentabilidad de cada proyecto

  Scenario: Visualización de detalle por tipo de ingreso
    Given que los ingresos están clasificados como fixed price o time & material
    When el gerente consulta el detalle financiero de un proyecto
    Then el sistema muestra la segmentación de ingresos por tipo y su contribución a la rentabilidad
