# Diagrama de Componentes - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 13/11/2025 |
| **Última actualización** | 13/11/2025 |

## Diagrama de Componentes (C4 Nivel 3)

```mermaid
graph TB
    subgraph "Externo: Contenedores"
        A1[Aplicación Web]
        D1[(Base de Datos)]
    end

    subgraph "Externo: Sistemas"
        ES1[Módulo Gestión Carga de Horas]
        ES_Roles[API Roles (Mulesoft)]
        ES_Proy[API Proyectos (Mulesoft)]
    end

    subgraph "Contenedor: API REST"
        subgraph "Capa de Controladores"
            C1[ConfiguracionCostosController]
            C2[ReportesController]
        end

        subgraph "Capa de Servicios (Lógica)"
            S1[ConfiguracionCostosService]
            S2[ReportesService]
        end

        subgraph "Capa de Repositorios (Datos)"
            R1[ConfiguracionCostosRepository]
        end

        subgraph "Capa de Clientes API"
            CL1[CargaHorasClient]
            CL2[RolesClient]
            CL3[ProyectosClient]
        end
    end

    %% --- Flujo de Interacciones ---

    %% Flujo de Configuración de Costos (US-001)
    A1 -- "API Request (CRUD Tarifas)" --> C1
    C1 -- "Usa" --> S1
    %% Guarda la tarifa en nuestra BD
    S1 -- "Usa" --> R1
    %% Obtiene la lista de seniorities
    S1 -- "Usa" --> CL2
    CL2 -- "API Request (GET Roles)" --> ES_Roles

    %% Flujo de Reporte de Costos (US-005, US-006)
    A1 -- "API Request (GET Reporte)" --> C2
    C2 -- "Usa" --> S2
    %% Obtiene la tarifa
    S2 -- "Usa" --> R1
    %% Obtiene las horas
    S2 -- "Usa" --> CL1
    %% Obtiene la lista de proyectos (para el filtro)
    S2 -- "Usa" --> CL3
    CL1 -- "API Request (GET Horas)" --> ES1
    CL3 -- "API Request (GET Proyectos)" --> ES_Proy

    %% Flujo de Exposición de Costos
    ES1 --> "API Request (GET Costos)" --> C2
```

*Diagrama de componentes del módulo Finanzas mostrando la estructura interna de componentes*

## Descripción de Componentes

### Capa de Controladores
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| ConfiguracionCostosController | Expone los endpoints (API) para el ABM (Alta, Baja, Modificación) de las tarifas de costo por seniority y vigencia | [Spring MVC/Express.js/etc.] |
| ReportesController | Expone los endpoints (API) para generar y consultar los reportes de costos, recibiendo filtros por mes o proyecto. | [Spring MVC/Express.js/etc.] |

### Capa de Servicios
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| ConfiguracionCostosService | Orquesta la gestión de tarifas. Usa el RolesClient para obtener la lista de seniorities ("Senior", "Junior", etc.) y el ConfiguracionCostosRepository para guardar las tarifas en la BD | [Java/Python/etc.] |
| ReportesService | Orquesta el cálculo de reportes de costos. Usa ProyectosClient para obtener la lista de proyectos, CargaHorasClient para obtener las horas, y ConfiguracionCostosRepository para obtener las tarifas | [Java/Python/etc.] |

### Capa de Repositorios
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| ConfiguracionCostosRepository | Componente de acceso a nuestra base de datos. Se encarga de guardar y recuperar las entidades de TarifaCostoSeniority y Vigencia | [JPA/Hibernate/etc.] |

### Capa de Clientes API
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| CargaHorasClient | Se comunica con la API del "Módulo Gestión Carga de Horas" (Squad 5) para obtener la cantidad de horas trabajadas | [JPA/Hibernate/etc.] |
| CargaHorasClient | Se comunica con la API Roles (Mulesoft) para obtener la lista de seniorities (experiencia) disponibles en PSA | [JPA/Hibernate/etc.] |
| CargaHorasClient | Se comunica con la API Proyectos (Mulesoft) para obtener la lista de proyectos (nombre) de PSA | [JPA/Hibernate/etc.] |

## Interacciones entre Componentes

| Origen | Destino | Tipo | Descripción |
|--------|---------|------|-------------|
| Aplicación Web | *Controller | HTTPS/JSON | La interfaz de usuario consume los endpoints de la API |
| ReportesService | CargaHorasClient | Llamada interna | El servicio de reportes delega la obtención de horas al cliente API |
| *Service | *Repository | Llamada interna | Los servicios de lógica delegan la persistencia y consulta de datos a los repositorios |
| *Repository | Base de Datos | SQL | El repositorio ejecuta las consultas contra la base de datos |
| Módulo Carga de Horas | Módulo Carga de Horas | HTTPS/JSON | El sistema externo consulta nuestro endpoint de reportes para obtener los costos mensuales |

## Notas Adicionales

No hay notas adicionales

---

**Versión:** 1.0  
**Estado:** Borrador
