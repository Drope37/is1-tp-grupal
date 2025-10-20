Feature: Automatización de facturación y carga horaria
  Como Gerente de Finanzas
  Quiero que el sistema genere automáticamente los hitos de facturación en base a las horas registradas
  Para reducir errores y optimizar el proceso de facturación

  Scenario: Generación automática de factura al cierre de hito
    Given que existen horas registradas en proyectos activos
    And el sistema de carga de horas está sincronizado con el módulo de finanzas
    When se alcanza un hito de facturación
    Then el sistema calcula el monto correspondiente y genera un registro de factura pendiente

  Scenario: Actualización de facturación al recibir nuevas horas
    Given que un empleado registra horas adicionales en un proyecto
    When el sistema sincroniza los datos con el módulo financiero
    Then se recalcula el monto a facturar y se actualiza el historial de hitos
