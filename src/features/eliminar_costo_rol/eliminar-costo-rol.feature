Feature: Eliminar costo por rol
  Como Gerente de Finanzas
  Quiero eliminar una tarifa registrada por id
  Para corregir registros erróneos y mantener la base de datos limpia

  Scenario: Borrar una tarifa existente por id
    Dado que existe una tarifa con id "c1", mes 11, año 2025, costo "$50" y rol "Semi-Senior"
    Cuando borro el costo con id "c1"
    Entonces no debe existir ninguna tarifa con id "c1" para el rol "Semi-Senior"