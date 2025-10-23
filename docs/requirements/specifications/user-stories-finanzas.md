# Historias de Usuario - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 20/10/2025 |
| **Última actualización** | 23/10/2025 |

## Matriz de Historias de Usuario

| Código | Título | Historia | Minutas | Feature File | Relaciones |
|--------|--------|----------|---------|--------------|------------|
| US-001 | Configurar costos de M.O. | Como Gerente de Finanzas, cuando gestiono las tarifas de costos de recursos, en el panel de Configuración de Finanzas, quiero registrar tarifas de costo por hora para cada seniority con un período de vigencia porque necesito asegurar que los cálculos de costos usen valores correctos y evitar la carga manual repetitiva. | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [configuracion_costos_mo.feature](../../../src/features/configuracion_costos_mo/configuracion_costos_mo.feature) | US-005 |
| US-002 | Registrar costos operativos | Como Gerente de Finanzas, cuando un proyecto incurre en un gasto, en la vista de gestión del proyecto, quiero registrar egresos que no son de M.O. (ej. licencias, infraestructura) porque necesito tener una visión completa de todos los costos del proyecto. | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [registro_costos_op.feature](../../../src/features/registro_costos_op/registro_costos_op.feature) | US-005 |
| US-003 | Registrar ingresos por licencias | Como Gerente de Finanzas, cuando se cierra la venta de un producto, en el panel de Ingresos del módulo, quiero registrar ingresos por la contratación de un producto (licencia) porque necesito asociar dichos ingresos a un proyecto o producto específico. | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [registro_ingresos_lic.feature](../../../src/features/registro_ingresos_lic/registro_ingresos_lic.feature) | US-007 |
| US-004 | Registrar ingresos por implementación | Como Gerente de Finanzas, cuando se factura un servicio de customización, en el panel de Ingresos del módulo, quiero registrar ingresos por implementaciones porque necesito diferenciar si el ingreso es "Fixed Price" o "Time & Material". | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [registro_ingresos_impl.feature](../../../src/features/registro_ingresos_impl/registro_ingresos_impl.feature) | US-007 |
| US-005 | Reporte de costos por proyecto | Como Gerente de Finanzas, cuando necesito analizar el gasto de un proyecto, en la sección de Reportes de Finanzas, quiero consultar un reporte de costos totales (M.O. y otros) porque necesito analizar el detalle de sus gastos. | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [reporte_costos_proyecto.feature](../../../src/features/reporte_costos_proyecto/reporte_costos_proyecto.feature) | US-001, US-002 |
| US-006 | Reporte de costos mensuales | Como Gerente de Finanzas, cuando realizo el cierre contable del mes, en la sección de Reportes de Finanzas, quiero consultar un reporte de costos consolidados por mes porque necesito evaluar el flujo de egresos de la compañía. | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [reporte_costos_mes.feature](../../../src/features/reporte_costos_mes/reporte_costos_mes.feature) | US-005 |
| US-007 | Reporte de rentabilidad | Como Gerente de Finanzas, cuando necesito evaluar el desempeño de un proyecto, en la sección de Reportes de Finanzas, quiero consultar un reporte que compare ingresos vs. egresos porque necesito determinar si el proyecto es rentable o no. | [Minuta - Gerente de Finanzas 2](../../meetings/meeting-20251016-gerente-de-finanzas.md) | [reporte_rentabilidad.feature](../../../src/features/reporte_rentabilidad/reporte_rentabilidad.feature) | US-003, US-004, US-005 |
| US-008 | Automatización de facturación y carga horaria | Como Gerente de Finanzas, cuando se registran las horas trabajadas en proyectos, donde la información se sincroniza desde el módulo de carga de horas, quiero que el sistema calcule y genere automáticamente los hitos de facturación porque necesito reducir errores y tiempos en el proceso de facturación. | [Minuta - Gerente de Finanzas 1](../../../src/meetings/meeting-20250918-gerente-de-finanzas.md) | [src/features/facturacion-automatica/facturacion-automatica.feature](../src/features/facturacion-automatica/facturacion-automatica.feature) | US-005, US-007 |

## Estructura de Feature Files

Los feature files deben ubicarse en:
```
src/
├── features/
│   ├── [feature-name]/
│   │   ├── [feature-name].feature
│   │   └── step_definitions/
│   │       └── [feature-name]_steps
│   └── [another-feature]/
│       ├── [another-feature].feature
│       └── step_definitions/
│           └── [another-feature]_steps
```

## Formato de Feature Files

### Estructura básica de un .feature:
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

## Notas Adicionales

- Todas las historias de usuario de este módulo se derivan de los requisitos funcionales identificados en la reunión con el Gerente de Finanzas.
- El cálculo de costos de Mano de Obra (M.O.) tiene una dependencia externa con el Módulo de Gestión de Carga de Horas, que proveerá la cantidad de horas trabajadas y el seniority del recurso que las cargó.

---

**Versión:** 2.0  
**Estado:** [Borrador]