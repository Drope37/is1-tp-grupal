# Diagrama de Contenedores - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 12/11/2025 |
| **Última actualización** | 29/11/2025 |

## Diagrama de Contenedores (C4 Nivel 2)

```mermaid
graph TB
    subgraph "External Users"
        U1[Gerente de Finanzas]
        U2[Desarrollador]
    end
    
    subgraph "External Systems"
        ES1["API Externa PSA (Mulesoft)"]
        ES2["API Gestión Horas (Squad 5)"]
    end
    
    subgraph "Módulo Finanzas"
        subgraph "Contenedores de Aplicación"
            W1["Single Page Application (React)"]
            A1["API Application (Spring Boot)"]
        end
        
        subgraph "Contenedores de Datos"
            D1[(Base de Datos PostgreSQL)]
        end
    end
    
    U1 -- "Visualiza reportes y configura costos (HTTPS)" --> W1
    U2 -- "Carga horas (HTTPS)" --> W1

    w1 -- "Realiza llamadas API (JSON/HTTPS)" --> A1

    A1 -- "Lectura/Escritura de tarifas (JDBC)" --> D1

    A1 -- "Obtiene Proyectos y Recursos (HTTPS)" --> ES1
    A1 -- "Obtiene Horas Cargadas (HTTPS)" --> ES2
```

*Diagrama de contenedores del módulo Finanzas mostrando la arquitectura de contenedores*

## Descripción de Contenedores

### Contenedores de Aplicación

| Contenedor | Tecnología | Responsabilidades |
|-------------|------------|------------------|
| Single Page Application | React, TailwindCSS | Proveer la interfaz gráfica para la gestión de costos, visualización de reportes y navegación entre módulos |
| API Application | Java 17, Spring Boot | Exponer endpoints REST, ejecutar la lógica de negocio (cálculo de costos mensuales), orquestar llamadas a APIs externas y gestionar la persistencia de tarifas |

### Contenedores de Datos

| Contenedor | Tecnología | Responsabilidades |
|-------------|------------|------------------|
| Base de Datos Finanzas | PostgreSQL | Almacenar la configuración de costos por rol/seniority y sus vigencias |

## Interacciones entre Contenedores

| Origen | Destino | Protocolo | Descripción |
|--------|---------|-----------|-------------|
| SPA (Frontend) | API Application | HTTP/REST | El frontend consume endpoints como /api/costos-rol, /api/reportes/mensual y /api/proyectos |
| API Application | Base de Datos | JDBC | El backend utiliza SQL nativo (DBConnection) para consultar y actualizar la tabla costo_roles |
| API Application | API Externa PSA | HTTP/REST | Se consulta para obtener la lista maestra de Proyectos y Recursos (Empleados) |
| API Application | API Squad 5 | HTTP/REST | Se consulta para obtener la carga de horas imputadas por proyecto y mes |

## Notas Adicionales

Este diseño establece los 3 contenedores principales que nuestro Squad deberá construir y mantener: el Frontend, el Backend (API) y la Base de Datos

---

**Versión:** 2.0  
**Estado:** Aprobado
