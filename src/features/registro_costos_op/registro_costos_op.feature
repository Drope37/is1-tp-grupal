Feature: Registro de costos operativos
  Como Gerente de Finanzas
  Quiero registrar egresos asociados a un proyecto que no son de mano de obra, como licencias o infraestructura
  Para tener una visión completa de todos los costos del proyecto.

  Scenario: Registrar un costo de infraestructura en un proyecto
    Given que estoy en la vista del "Proyecto Alpha"
    When voy a la sección de "Costos" y selecciono "Registrar Costo Operativo"
    And ingreso "Costo Servidor AWS" por un monto de $1200
    And selecciono la fecha "20/10/2025"
    Then el sistema debe registrar el egreso de $1200 en el "Proyecto Alpha".