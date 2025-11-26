# Diagrama de Contenedores - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 12/11/2025 |
| **Última actualización** | 12/11/2025 |

## Diagrama de Contenedores (C4 Nivel 2)

```mermaid
graph TB
    subgraph "External Users"
        U1[Gerente de Finanzas]
    end
    
    subgraph "External Systems"
        ES1[Módulo Gestión Carga de Horas]
        ES2[Sistema ERP]
    end
    
    subgraph "Módulo Finanzas"
        subgraph "Contenedores de Aplicación"
            A1[Aplicación Web]
            A2[API REST]
        end
        
        subgraph "Contenedores de Datos"
            D1[(Base de Datos)]
        end
    end
    
    U1 -- "Usa (HTTPS)" --> A1
    A1 -- "Realiza llamadas API (HTTPS)" --> A2
    A2 -- "Lee/Escribe" --> D1

    A2 -- "Consulta horas y seniority (API/HTTPS)" --> ES1
    A2 -- "Envía hitos de facturación (API/HTTPS)" --> ES2
    ES1 -- "Consulta costos mensuales (API/HTTPS)" --> A2
```

*Diagrama de contenedores del módulo Finanzas mostrando la arquitectura de contenedores*

## Descripción de Contenedores

### Contenedores de Aplicación

| Contenedor | Tecnología | Responsabilidades |
|-------------|------------|------------------|
| Aplicación Web | [React / Angular / Vue] | Provee la interfaz gráfica al Gerente de Finanzas para configurar tarifas y consultar reportes |
| API REST | [Spring Boot / Node.js] | Implementa la lógica de negocio, calcula costos, se comunica con la BD y sirve como punto de entrada para el frontend y otros módulos |

### Contenedores de Datos

| Contenedor | Tecnología | Responsabilidades |
|-------------|------------|------------------|
| Base de Datos | [PostgreSQL / MySQL] | Almacena persistentemente las tarifas por seniority, vigencias, costos operativos, ingresos y reportes generados |

## Interacciones entre Contenedores

| Origen | Destino | Protocolo | Descripción |
|--------|---------|-----------|-------------|
| Gerente de Finanzas | Aplicación Web | HTTPS | El usuario accede a la interfaz |
| Aplicación Web | API REST | HTTPS/JSON | La aplicación web consume los datos de la API |
| API REST | Base de Datos | JDBC/SQL | La API persiste y consulta datos de costos |
| API REST | Módulo Carga de Horas | HTTPS/JSON | Consulta las horas trabajadas y el seniority de los empleados para calcular costos |
| API REST | Sistema ERP | HTTPS/JSON | Envía información contable y de facturación al ERP de PSA |
| Módulo Carga de Horas | API REST | HTTPS/JSON | onsume los costos mensuales expuestos por nuestro módulo, según la minuta del 30/10 |

## Notas Adicionales

Este diseño establece los 3 contenedores principales que nuestro Squad deberá construir y mantener: el Frontend, el Backend (API) y la Base de Datos

---

**Versión:** 1.0  
**Estado:** Borrador
