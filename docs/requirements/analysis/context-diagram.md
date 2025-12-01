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
        U2[Desarrollador]
    end

    subgraph "External Systems"
        ES1["API Gestión Horas (Squad 5)"]
        ES2["PSA Core (MuleSoft)"]
    end

    subgraph "Our System"
        S1[Módulo Finanzas]
    end

    U1 -- "Configura tarifas, visualiza reportes de costos y rentabilidad" --> S1
    U2 -- "Registra carga de horas en proyectos" --> S1
    
    S1 -- "Consulta horas imputadas por recurso" --> ES1
    S1 -- "Consulta Proyectos, Recursos y Roles vigentes" --> ES2
```

*Diagrama de contexto del módulo Finanzas mostrando las interacciones con usuarios y sistemas externos*

## Descripción del Sistema

### Sistema Principal
- **Nombre:** Modulo Finanzas
- **Propósito:** Centralizar la gestión económica de los proyectos, calculando costos basados en horas trabajadas y tarifas por rol, y comparándolos con los ingresos
- **Responsabilidades:**
    - Gestión de tarifas (Costos por Rol/Seniority)
    - Cálculo de costos mensuales por proyecto (integrando horas de Squad 5)
    - Generación de reportes de rentabilidad

### Usuarios Externos
| Usuario | Descripción | Interacciones |
|---------|-------------|---------------|
| Gerente de Finanzas | Responsable de la rentabilidad de la empresa | Configura los costos de los roles, registra ingresos y consulta reportes financieros para la toma de decisiones |
| Gerente de Finanzas | Empleado técnico de la empresa | Accede al sistema para cargar sus horas trabajadas en los proyectos asignados |

### Sistemas Externos
| Sistema | Descripción | Tipo de Interacción |
|---------|-------------|-------------------|
| API Gestión Horas (Squad 5) | Sistema externo que almacena o valida la lógica de tiempos | API REST (Consulta de horas) |
| PSA Core (MuleSoft) | Sistema central de la empresa (Legacy/Integración) | API REST (Consulta de Proyectos, Empleados y Roles) |

## Notas Adicionales

Este diagrama define el límite de nuestro sistema. Todo lo que está fuera del cuadro "Módulo Finanzas" no es nuestra responsabilidad de construir, pero sí de interactuar

---

**Versión:** 1.0
**Estado:** Aprobado
