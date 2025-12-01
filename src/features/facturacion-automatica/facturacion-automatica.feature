@pending
Feature: Automatización de facturación y carga horaria
  Como Gerente de Finanzas
  Quiero que el sistema genere automáticamente los hitos de facturación en base a las horas registradas
  Para reducir errores y optimizar el proceso de facturación

  Scenario: Generación automática de factura al cierre de hito
    Dado que existen horas registradas en proyectos activos
    Y el sistema de carga de horas está sincronizado con el módulo de finanzas
    Cuando se alcanza un hito de facturación
    Entonces el sistema calcula el monto correspondiente y genera un registro de factura pendiente

  Scenario: Actualización de facturación al recibir nuevas horas
    Dado que un empleado registra horas adicionales en un proyecto
    Cuando el sistema sincroniza los datos con el módulo financiero
    Entonces se recalcula el monto a facturar y se actualiza el historial de hitos
