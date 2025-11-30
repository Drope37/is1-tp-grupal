# Diagrama de Código - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 29/11/2025 |
| **Última actualización** | 29/11/2025 |

## Diagrama de Código (C4 Nivel 4)

```mermaid
classDiagram
    class CostoRolController {
        +obtenerCostosRol(): List~CostoRol~
        +obtenerCostosRolPorId(id: String): ResponseEntity
        +crearCosto(request: CostoDTO): ResponseEntity
        +actualizarCosto(id: String, request: CostoDTO): ResponseEntity
    }

    class ReporteController {
        +obtenerReporteMensual(): List~CostoProyectoMes~
    }
    
    class CostoRolService {
        +obtenerCostosVigentes(): List~CostoRol~
        +obtenerCostoRol(rolId: String): CostoRol
        +obtenerCostosPorRol(rolId: String): List~CostoRol~
    }

    class CreateCostoService {
        +crear_costo(id: String, mes: int, anio: int, cost: String, rol: String): void
        -verificar_fechas(conn: Connection, desde: LocalDate, hasta: LocalDate, rol: String): boolean
    }

    class CalculadoraCostoProyecto {
        +calcularCostoProyectos(proyectos: List~Proyecto~): List~CostoProyectoMes~
    }

    class CostoRolRepository {
        +obtenerCostosVigentes(): List~CostoRol~
        +obtenerCostosPorRol(rolId: String): List~CostoRol~
        +obtenerCostoPorRol(rolId: String): CostoRol
    }

    class CostoRol {
        -id: String
        -rolId: String
        -costo: double
        -fecha: LocalDate
        +getId(): String
        +getCosto(): double
        +getFecha(): LocalDate
    }

    CostoRolController --> CostoRolService
    CostoRolController --> CreateCostoService
    ReporteController --> CalculadoraCostoProyecto
    CostoRolService --> CostoRolRepository
    CostoRolRepository ..> CostoRol
```

*Diagrama de código del módulo Finanzas mostrando las clases principales y sus relaciones*

## Descripción de Clases

### Controladores
| Clase | Responsabilidades | Métodos Principales |
|-------|------------------|-------------------|
| CostoRolController | Exponer endpoints para gestión de costos | obtenerCostosRol, crearCosto, actualizarCosto |
| ReporteController | Exponer endpoint de reporte mensual | obtenerReporteMensual |
| ProyectoController | Proxy para proyectos externos | obtenerProyectos |

### Servicios
| Clase | Responsabilidades | Métodos Principales |
|-------|------------------|-------------------|
| CostoRolService | Lógica de lectura de costos | obtenerCostosVigentes, obtenerCostoRol |
| CreateCostoService | Inserción de costos con validación temporal | crear_costo, verificar_fechas |
| UpdateCostoService | Actualización de costos existentes | actualizarCosto |
| CalculadoraCostoProyecto | Cálculo matemático de costos totales | calcularCostoProyectos |
| ConsumoAPIService | Comunicación HTTP con sistemas externos | obtenerProyectos, consultarHorasProyectoMes |

### Repositorios
| Clase | Responsabilidades | Métodos Principales |
|-------|------------------|-------------------|
| CostoRolRepository | Consultas SQL a la tabla costo_roles | obtenerCostosVigentes, obtenerCostoPorRol |
| DBConnection | Gestión de conexión JDBC | getConnection, createTables |

### Entidades
| Clase | Responsabilidades | Atributos Principales |
|-------|------------------|---------------------|
| CostoRol | Representa un costo unitario por rol en BD | id, rolId, costo, fecha |
| CostoDTO | Objeto de transferencia para requests de API | rolId, seniority, costo, mes, anio |
| CostoProyectoMes | Resultado del reporte agrupado por proyecto | proyecto, costoMes, costoTotal |
| Proyecto | Representación local de un proyecto externo | id, nombre, descripcion |

## Patrones de Diseño Utilizados

- **MVC (Model-View-Controller):** Estructura base de la aplicación Spring Boot
- **Repository Pattern:** CostoRolRepository encapsula el acceso a datos, aunque se implementa con JDBC
- **DTO (Data Transfer Object):** Uso de CostoDTO para desacoplar la entidad de base de datos de la petición HTTP
- **Service Layer:** Lógica de negocio separada de los controladores (ej. CalculadoraCostoProyecto)

## Notas Adicionales

La clase CalculadoraCostoProyecto no es un Bean de Spring singleton, se instancia bajo demanda en el controlador para mantener el estado del cálculo aislado por request

---

**Versión:** 1.0  
**Estado:** Aprobado
