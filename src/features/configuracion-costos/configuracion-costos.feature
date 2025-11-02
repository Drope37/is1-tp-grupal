Feature: Configuración de costos por vigencias
  Como Gerente de Finanzas
  Quiero poder configurar costos y tarifas por vigencia
  Para evitar recargar información y mantener actualizados los valores de costos

  Scenario: Registro de nueva vigencia de costos
    Given que el sistema permite definir períodos de vigencia
    When el gerente crea una nueva configuración de costos con fecha de inicio y fin
    Then los valores de costos se aplican automáticamente a los proyectos dentro de ese período

  Scenario: Actualización automática de tarifas al cambiar de vigencia
    Given que una vigencia de costos llega a su fecha de finalización
    When comienza una nueva vigencia definida
    Then el sistema actualiza los costos aplicables sin requerir intervención manual
