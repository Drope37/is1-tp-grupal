# Diseño de Base de Datos - Finanzas

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1 |
| **Fecha de creación** | 29/11/2025 |
| **Última actualización** | 29/11/2025 |

## Diagrama Entidad-Relación

```mermaid
erDiagram
    COSTO_ROLES {
        varchar(255) id_costo PK
        date fecha_inicio
        date fecha_fin
        money costo
        varchar(255) id_rol
    }
    
    ROL_EXTERNO {
        string id PK
        string nombre
    }
    
    COSTO_ROLES }|--|| ROL_EXTERNO : "define costo para"
```

*Diagrama entidad-relación del módulo Finanzas. Nota: ROL_EXTERNO es una entidad conceptual externa, no persistida en esta BD.*

## Descripción de Entidades

### costo_roles
- **Descripción:** Tabla que almacena el historial de tarifas monetarias asignadas a los roles/seniorities
- **Propósito:** Permitir el cálculo de costos de proyectos en cualquier momento del tiempo, basándose en la vigencia de la tarifa
- **Atributos principales:** id_costo, costo, id_rol, fecha_inicio

### ROL_EXTERNO
- **Descripción:** Entidad conceptual que representa los roles (ej. "Desarrollador Senior") definidos en el sistema de RRHH
- **Propósito:** Proveer la referencia (id_rol) para asociar un costo
- **Atributos principales:** id, nombre

## Relaciones entre Entidades

| Entidad Origen | Relación | Entidad Destino | Cardinalidad | Descripción |
|----------------|----------|-----------------|--------------|-------------|
| costo_roles | define costo para | ROL_EXTERNO | N:1 | Múltiples registros de costo (históricos) pueden referir al mismo rol externo |

## Diccionario de Datos

| Entidad | Atributo | Descripción | Tipo | Restricciones |
|---------|----------|-------------|------|---------------|
| costo_roles | id_costo | Identificador único del registro de costo | VARCHAR(255) | PRIMARY KEY |
| costo_roles | fecha_inicio | Fecha de inicio de vigencia de la tarifa | DATE | NOT NULL |
| costo_roles | fecha_fin | Fecha de fin de vigencia de la tarifa | DATE | NOT NULL |
| costo_roles | costo | Valor monetario de la hora | MONEY | NOT NULL |
| costo_roles | id_rol | Identificador del rol (del sistema externo) | VARCHAR(255) | NOT NULL |

## Consideraciones Técnicas

### Tecnología de Base de Datos
- **SGBD:** PostgreSQL
- **Versión:** 14+ (NeonDB)
- **Configuración:** Uso de tipo de dato MONEY para precisión financiera

### Índices
| Tabla | Columna | Tipo | Propósito |
|-------|---------|------|-----------|
| costo_roles | id_costo | B-tree | Clave primaria, búsqueda por ID |
| costo_roles | id_rol | B-tree | (Implícito) Optimización de búsquedas de costos por rol específico |

### Restricciones
- **Claves Primarias:** id_costo
- **Validación Lógica:** Se implementa validación en la capa de servicio (CreateCostoService) para asegurar que no existan rangos de fechas superpuestos (fecha_inicio, fecha_fin) para un mismo id_rol

## Notas Adicionales

El diseño es desnormalizado respecto a los datos del proyecto y recursos, ya que estos residen en sistemas externos y se consultan vía API, almacenando localmente solo la información financiera estricta (costo_roles)

---

**Versión:** 1.0  
**Estado:** Aprobado
