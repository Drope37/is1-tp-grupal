Feature: Crear costo por rol
  Como Gerente de Finanzas
  Quiero registrar una tarifa por hora para un rol
  Para que los cálculos de costos usen la tarifa correcta

  Scenario: Registrar tarifa por seniority
    Dado que no existe una tarifa vigente para el rol "Semi-Senior" en mes 11 año 2025
    Cuando creo un costo con id "c1", mes 11, año 2025, costo "$50" y rol "Semi-Senior"
    Entonces debe existir una tarifa de "$50" para el rol "Semi-Senior"
