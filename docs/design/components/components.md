# Diagrama de Componentes - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 13/11/2025 |
| **Última actualización** | 29/11/2025 |

## Diagrama de Componentes (C4 Nivel 3)

```mermaid
graph TB
    subgraph "API Application (Spring Boot)"

        subgraph "Controller Layer"
            C1[CostoRolController]
            C2[ReporteController]
            C3[ProyectoController]
            C4[RecursoController]
        end

        subgraph "Service Layer"
            S1[CostoRolService]
            S2[CreateCostoService]
            S3[UpdateCostoService]
            S4[DeleteCostoService]
            S5[CalculadoraCostoProyecto]
            S6[ConsumoAPIService]
            S7[ProyectoService]
            S8[RecursoService]
        end

        subgraph "Repository Layer"
            R1[CostoRolRepository]
            R2[DBConnection]
        end
    end

    subgraph "External"
        DB1[(PostgreSQL)]
        EXT_API[APIs Externas]
    end

    %% --- Flujo de Interacciones ---

    %% Relaciones Controller -> Service
    C1 --> S1
    C1 --> S2
    C1 --> S3
    C2 --> S5
    C2 --> S6
    C3 --> S6
    C4 --> S6

    %% Relaciones Service -> Service/Repo
    S1 --> R1
    S5 --> S1
    S5 --> S6
    S2 --> R2
    S3 --> R2
    S4 --> R2
    S7 --> S6
    S8 --> S6

    %% Relaciones Repo -> DB
    R1 --> R2
    R2 --> DB1

    %% Relaciones Service -> External
    S6 --> EXT_API
```

*Diagrama de componentes del módulo Finanzas mostrando la estructura interna de componentes*

## Descripción de Componentes

### Capa de Controladores
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| CostoRolController | Manejo de requests HTTP para el ABM de costos (GET, POST, PUT) | Spring MVC / RestController |
| ReporteController | Manejo de requests para la generación de reportes de costos mensuales | Spring MVC / RestController |
| ProyectoController | Exposición de proyectos disponibles (Proxy hacia API externa) | Spring MVC / RestController |
| RecursoController | Exposición de recursos/empleados (Proxy hacia API externa) | Spring MVC / RestController |

### Capa de Servicios
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| CostoRolService | Lógica de negocio para la consulta y validación de costos vigentes | Java Class / Spring Service |
| CreateCostoService | Lógica para la creación de nuevos costos con validación de solapamiento de fechas | Java Class / Spring Service |
| UpdateCostoService | Lógica para la actualización de montos y vigencias de costos | Java Class / Spring Service |
| CalculadoraCostoProyecto | Motor de cálculo que cruza horas trabajadas con tarifas por rol | Java Class |
| ConsumoAPIService | Cliente HTTP centralizado para comunicación con APIs externas (PSA y Squad 5) | Spring RestTemplate |

### Capa de Acceso a Datos
| Componente | Responsabilidades | Tecnología |
|------------|------------------|------------|
| CostoRolRepository | Abstracción de consultas de lectura a la base de datos (SELECT) | JDBC Nativo |
| DBConnection | Gestión de conexión JDBC, ejecución de sentencias SQL crudas y creación de tablas | JDBC / DataSource |

## Interacciones entre Componentes

| Origen | Destino | Tipo | Descripción |
|--------|---------|------|-------------|
| CostoRolController | CreateCostoService | Llamada directa | Solicita la creación de una nueva tarifa validando fechas |
| ReporteController | CalculadoraCostoProyecto | Llamada directa | Inicia el proceso de cálculo de costos para todos los proyectos |
| CalculadoraCostoProyecto | ConsumoAPIService | Llamada directa | Solicita las horas trabajadas por proyecto y mes a la API externa |
| CalculadoraCostoProyecto | CostoRolService | Llamada directa | Solicita la tarifa vigente del rol para el periodo analizado |
| CostoRolRepository | DBConnection | Llamada directa | Obtiene la conexión activa para ejecutar queries SQL |
| ConsumoAPIService | External API | HTTP/REST | Realiza peticiones GET a Mulesoft o API de Squad 5 |

## Notas Adicionales

El diseño utiliza JDBC nativo en lugar de JPA/Hibernate para un control granular de las consultas SQL y optimización del rendimiento en operaciones batch

---

**Versión:** 2.0  
**Estado:** Aprobado
