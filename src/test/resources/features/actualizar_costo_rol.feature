Feature: Actualizar costo por rol
  Como Gerente de Finanzas
  Quiero actualizar la tarifa registrada para un rol por id
  Para corregir montos y periodos sin crear registros duplicados

  Scenario: Actualizar el monto de una tarifa existente
    Dado que existe una tarifa con id "c1", mes 11, año 2025, costo "50" y rol "Semi-Senior"
    Cuando actualizo el costo con id "c1" a 75.0 para mes 11 año 2025
    Entonces debe existir una tarifa de 75.0 para el rol "Semi-Senior" con id "c1"