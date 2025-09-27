# Diagrama de Contexto - [Nombre del Módulo]

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | [Nombre del módulo] |
| **Squad** | [Nombre del squad] |
| **Fecha de creación** | [DD/MM/YYYY] |
| **Última actualización** | [DD/MM/YYYY] |

## Diagrama de Contexto (C4 Nivel 1)

```mermaid
graph TB
    subgraph "External Users"
        U1[Usuario Final]
        U2[Administrador]
        U3[Cliente]
    end
    
    subgraph "External Systems"
        ES1[Sistema de Autenticación]
        ES2[Sistema de Pagos]
        ES3[Base de Datos Externa]
    end
    
    subgraph "Our System"
        S1[[Módulo [Nombre del Módulo]]]
    end
    
    U1 --> S1
    U2 --> S1
    U3 --> S1
    S1 --> ES1
    S1 --> ES2
    S1 --> ES3
```

*Diagrama de contexto del módulo [Nombre del módulo] mostrando las interacciones con usuarios y sistemas externos*

## Descripción del Sistema

### Sistema Principal
- **Nombre:** [Nombre del módulo]
- **Propósito:** [Descripción del propósito del módulo]
- **Responsabilidades:** [Lista de responsabilidades principales]

### Usuarios Externos
| Usuario | Descripción | Interacciones |
|---------|-------------|---------------|
| [Usuario 1] | [Descripción del usuario] | [Tipo de interacciones] |
| [Usuario 2] | [Descripción del usuario] | [Tipo de interacciones] |

### Sistemas Externos
| Sistema | Descripción | Tipo de Interacción |
|---------|-------------|-------------------|
| [Sistema 1] | [Descripción del sistema] | [API/REST/Base de datos] |
| [Sistema 2] | [Descripción del sistema] | [API/REST/Base de datos] |

## Notas Adicionales

[Información adicional sobre el contexto del sistema, consideraciones técnicas, o cualquier detalle relevante]

---

**Versión:** 1.0  
**Estado:** [Borrador/En revisión/Aprobado]
