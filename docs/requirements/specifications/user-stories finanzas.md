# Historias de Usuario - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | squad 1 |
| **Fecha de creación** | 20/10/2025 |
| **Última actualización** | 20/10/2025 |

## Matriz de Historias de Usuario

## Matriz de Historias de Usuario

| Código | Título | Historia | Minutas | Feature File | Relaciones |
|--------|--------|----------|---------|---------------|-------------|
| US-001 | Automatización de facturación y carga horaria | Como Gerente de Finanzas, cuando se registran las horas trabajadas en proyectos, donde la información se sincroniza desde el módulo de carga de horas, quiero que el sistema calcule y genere automáticamente los hitos de facturación porque necesito reducir errores y tiempos en el proceso de facturación. | [meeting-20250918-gerente-de-finanzas.md](../docs/meetings/meeting-20250918-gerente-de-finanzas.md) | [src/features/facturacion-automatica/facturacion-automatica.feature](../src/features/facturacion-automatica/facturacion-automatica.feature) | [US-002, US-003] |
| US-002 | Reportes de costos y rentabilidad | Como Gerente de Finanzas, cuando analizo los resultados financieros de los proyectos, donde el sistema consolida ingresos y egresos, quiero acceder a reportes de costos y rentabilidad por proyecto y por mes porque necesito evaluar la eficiencia y tomar decisiones estratégicas. | [meeting-20251016-gerente-de-finanzas.md](../docs/meetings/meeting-20251016-gerente-de-finanzas.md) | [src/features/reportes-costos/reportes-costos.feature](../src/features/reportes-costos/reportes-costos.feature) | [US-001, US-003] |
| US-003 | Configuración de costos por vigencias | Como Gerente de Finanzas, cuando gestiono las tarifas de recursos o licencias, donde existen cambios de precios por período, quiero poder configurar costos por vigencia porque necesito evitar cargas repetitivas y mantener actualizados los valores en el tiempo. | [meeting-20251016-gerente-de-finanzas.md](../docs/meetings/meeting-20251016-gerente-de-finanzas.md) | [src/features/configuracion-costos/configuracion-costos.feature](../src/features/configuracion-costos/configuracion-costos.feature) | [US-001, US-002] |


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

[Información adicional sobre las historias de usuario, criterios de aceptación, o cualquier detalle relevante]

---

**Versión:** 1.0  
**Estado:** [Borrador/En revisión/Aprobado]
