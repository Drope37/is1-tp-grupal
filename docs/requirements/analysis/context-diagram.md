# Diagrama de Contexto - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 06/11/2025 |
| **Última actualización** | 13/11/2025 |

## Diagrama de Contexto (C4 Nivel 1)

```mermaid
graph TB
    subgraph "External Users"
        U1[Gerente de Finanzas]
    end

    subgraph "External Systems"
        ES1[Módulo Gestion Carga de Horas]
        ES2[Sistema ERP]
    end

    subgraph "Our System"
        S1[Módulo Finanzas]
    end

    U1 -- "Configura tarifas, registra ingresos/egresos y consulta reportes" --> S1
    S1 -- "Consulta horas trabajadas y seniority de empleados" --> ES1
    S1 -- "Envía hitos de facturación e información contable" --> ES2
    ES1 -- "Consulta costos mensuales" --> S1
```

*Diagrama de contexto del módulo Finanzas mostrando las interacciones con usuarios y sistemas externos*

## Descripción del Sistema

### Sistema Principal
- **Nombre:** Modulo Finanzas
- **Propósito:** Permitir el registro, seguimiento y análisis financiero de los proyectos y productos gestionados en PSA
- **Responsabilidades:**
    - Gestionar costos de mano de obra (basado en tarifas por seniority) y costos operativos
    - Registrar ingresos por licencias e implementaciones (Fixed Price / Time & Material)
    - Generar reportes de costos y rentabilidad por proyecto y por mes

### Usuarios Externos
| Usuario | Descripción | Interacciones |
|---------|-------------|---------------|
| Gerente de Finanzas | Responsable de la contabilidad, costos y facturación de la empresa | Utiliza el módulo para configurar tarifas, registrar todos los movimientos financieros (ingresos/egresos) y consumir reportes para la toma de decisiones |

### Sistemas Externos
| Sistema | Descripción | Tipo de Interacción |
|---------|-------------|-------------------|
| Módulo Gestión Carga de Horas | Sistema que gestiona las horas trabajadas. Nuestro módulo le consulta horas y ellos consultan los costos mensuales | API |
| Sistema ERP | Software de planificación de recursos empresariales existente en PSA | API |

## Notas Adicionales

Este diagrama define el límite de nuestro sistema. Todo lo que está fuera del cuadro "Módulo Finanzas" no es nuestra responsabilidad de construir, pero sí de interactuar

---

**Versión:** 1.0
**Estado:** Borrador