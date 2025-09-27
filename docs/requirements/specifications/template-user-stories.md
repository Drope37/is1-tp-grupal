# Historias de Usuario - [Nombre del Módulo]

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | [Nombre del módulo] |
| **Squad** | [Nombre del squad] |
| **Fecha de creación** | [DD/MM/YYYY] |
| **Última actualización** | [DD/MM/YYYY] |

## Matriz de Historias de Usuario

| Código | Título | Historia | Minutas | Feature File | Relaciones |
|--------|--------|----------|---------|--------------|------------|
| US-001 | [Título de la historia] | Como [quién] cuando [cuándo] donde [dónde], quiero [qué] porque [por qué] | [Enlace a minuta] | [Enlace a feature file] | [US-002, US-003] |
| US-002 | [Título de la historia] | Como [quién] cuando [cuándo] donde [dónde], quiero [qué] porque [por qué] | [Enlace a minuta] | [Enlace a feature file] | [US-001] |
| US-003 | [Título de la historia] | Como [quién] cuando [cuándo] donde [dónde], quiero [qué] porque [por qué] | [Enlace a minuta] | [Enlace a feature file] | [US-001, US-004] |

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
