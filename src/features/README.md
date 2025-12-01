# Feature Files Gherkin

## Información del Módulo

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | squad 1 |
| **Fecha de creación** | 20/10/2025 |
| **Última actualización** | 20/10/2025 |

## Estructura de Feature Files

```
src/features/
├── [feature-name]/
│   ├── [feature-name].feature
│   └── step_definitions/
│       └── [feature-name]_steps
└── [another-feature]/
    ├── [another-feature].feature
    └── step_definitions/
        └── [another-feature]_steps
```

## Feature Files por Historia de Usuario

| Código HDU | Feature File (ruta relativa) | Escenarios | Estado |
|------------|-----------------------------|------------:|--------|
| US-001 | [actualizar_costo_rol/actualizar_costo_rol.feature](actualizar_costo_rol/actualizar_costo_rol.feature) | n/a | En progreso |
| US-002 | [calcular_costo_proyecto/calcular-costo-proyecto.feature](calcular_costo_proyecto/calcular-costo-proyecto.feature) | n/a | En progreso |
| US-003 | [configuracion_costos_mo/configuracion_costos_mo.feature](configuracion_costos_mo/configuracion_costos_mo.feature) | n/a | En progreso |
| US-004 | [consultar_costo_rol/consultar-costo-rol.feature](consultar_costo_rol/consultar-costo-rol.feature) | n/a | En progreso |
| US-005 | [crear_costo_rol/crear-costo-rol.feature](crear_costo_rol/crear-costo-rol.feature) | n/a | En progreso |
| US-006 | [eliminar_costo_rol/eliminar-costo-rol.feature](eliminar_costo_rol/eliminar-costo-rol.feature) | n/a | En progreso |
| US-007 | [facturacion-automatica/facturacion-automatica.feature](facturacion-automatica/facturacion-automatica.feature) | n/a | En progreso |
| US-008 | [registro_ingresos_impl/registro_ingresos_impl.feature](registro_ingresos_impl/registro_ingresos_impl.feature) | n/a | En progreso |
| US-009 | [registro_ingresos_lic/registro_ingresos_lic.feature](registro_ingresos_lic/registro_ingresos_lic.feature) | n/a | En progreso |
| US-010 | [reporte_costos_mes/reporte_costos_mes.feature](reporte_costos_mes/reporte_costos_mes.feature) | n/a | En progreso |
| US-011 | [reporte_costos_proyecto/reporte_costos_proyecto.feature](reporte_costos_proyecto/reporte_costos_proyecto.feature) | n/a | En progreso |
| US-012 | [reporte_rentabilidad/reporte_rentabilidad.feature](reporte_rentabilidad/reporte_rentabilidad.feature) | n/a | En progreso |



## Formato de Feature Files

### Estructura básica:
```gherkin
Feature: [Nombre de la funcionalidad]
  Como [tipo de usuario]
  Quiero [funcionalidad]
  Para [beneficio]

  Scenario: [Nombre del escenario]
    Given [condición inicial]
    When [acción del usuario]
    Then [resultado esperado]

  Scenario: [Otro escenario]
    Given [condición inicial]
    When [acción del usuario]
    Then [resultado esperado]
```

### Step Definitions:
- **Ubicación:** `src/features/[feature-name]/step_definitions/`
- **Formato:** `[feature-name]_steps`
- **Implementación:** Según el framework utilizado

## Frameworks Recomendados

- **Java:** Cucumber + JUnit
- **JavaScript:** Cucumber + Jest
- **Python:** Behave + pytest
- **C#:** SpecFlow + NUnit

## Notas Adicionales

[Información adicional sobre los feature files, convenciones de naming, o cualquier detalle relevante]

---

**Versión:** 1.0  
**Estado:** [Borrador/En revisión/Aprobado]
