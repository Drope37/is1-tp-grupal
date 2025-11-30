Feature: Consultar costos por rol
  Como Gerente de Finanzas
  Quiero consultar las tarifas registradas para un rol
  Para verificar que las tarifas creadas estén disponibles para su uso

  Scenario: Consultar tarifas de un rol
    Dado que existe una tarifa con id "c1", mes 11, año 2025, costo "$50" y rol "Semi-Senior"
    Cuando consulto los costos para el rol "Semi-Senior"
    Entonces debo ver una tarifa de "$50" en la lista de resultados
