Feature: Registro de ingresos por licencias
  Como Gerente de Finanzas
  Quiero registrar los ingresos por la contratación de un producto (licencia) por parte de un cliente
  Para asociar dichos ingresos a un proyecto o producto específico.

  Scenario: Registrar un ingreso por venta de licencia
    Given que estoy en la sección de "Ingresos"
    When selecciono "Registrar Ingreso"
    And elijo el "Cliente X" y el "Producto PSA Spring ERP"
    And ingreso un monto de $15000 por el concepto "Venta Licencia Anual"
    Then el sistema debe registrar el ingreso de $15000 asociado al producto.