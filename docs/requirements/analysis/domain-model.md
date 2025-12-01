# Modelo de Dominio - [Nombre del Módulo]

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1|
| **Fecha de creación** | 20/10/2025 |
| **Última actualización** | 20/10/2025 |

## Diagrama del Modelo de Dominio

![Domain Model Diagram](../../../images/diagrams/domain-model.svg)

*Diagrama del modelo de dominio para el módulo de finanzas*

## Entidades del Dominio

### Proyecto
- **Descripción:** Actividades y recursos utilizados para cumplir un objetivo solicitado por un cliente.  
- **Responsabilidades:**  
  - Tener informacion de recursos que trabajan en él.  
  - Generar productos.  
- **Atributos principales:** `codigoProy`, `nombre`, `descripcion`.

### CostoRol
- **Descripción:** Representa los costos de mano de obra asociados a un proyecto.  
- **Responsabilidades:**  
  - Indicar el valor del costo.  
- **Atributos principales:** `codigoCosto`, `costo`, `fecha`.

### Rol
- **Descripción:** Representa la función que tiene un recurso en el proyecto
- **Responsabilidades:**  
  - Indicar la función que cumple un recurso en el proyecto
- **Atributos principales:** `codigoRol`, `nombre`, `experiencia`.

### Recurso
- **Descripción:** Persona que trabaja en proyectos dentro de la organización.  
- **Responsabilidades:**  
  - Participar en proyectos.  
  - Registrar horas trabajadas.   
- **Atributos principales:** `codigoRecurso`, `nombre`, `apellido`, `dni`.

### RecursoHoras
- **Descripción:** Horas empleadas por un recurso en un período  
- **Responsabilidades:**  
  - Determinar las horas de recurso en un período   
- **Atributos principales:** `codigoRecursoHora`, `horas`.


## Relaciones entre Entidades

| Entidad Origen | Relación | Entidad Destino | Descripción |
|----------------|----------|-----------------|-------------|
| Proyecto| Uno a muchos | CostoRol | De un proyecto surgen muchos costos |
| Proyecto | Muchos a muchos | Recurso | Muchos recursos trabajan en proyectos |
| CostoRol| Uno a Uno | Rol | El costo esta asociado a un rol |
| Recurso | Muchos a Uno | Rol | Un recurso tiene un rol asignado |
| Recurso | Uno a muchos | RecursoHoras | Cada recurso genera varios consumos de horas |

## Diccionario de Datos

| Entidad | Atributo | Descripción | Tipo Primitivo |
|----------|-----------|-------------|----------------|
| Proyecto | codigoProy | Identificador único del proyecto | String |
| Proyecto | nombre | Nombre del proyecto | String |
| Proyecto | descripcion | descripción del proyecto | String |
| Rol | codigoRol | Identificador único del rol | String |
| Rol | nombre | Nombre del rol | String |
| Rol | experiencia | Niveo de experiencia del rol (senior, junior, ect)  | String 
| CostoRol | codigoCostoRol | Identificador único del costo de un rol | String 
| CostoRol | costo | Monto del costo | double 
| CostoRol | fecha | Fecha de registro del costo | Date 
| Recurso | codigoRecurso | Identificador único del recurso | String 
| Recurso | nombre | Nombre del recurso | String 
| Recurso | apellido | Apellido del recurso| String 
| Recurso | dni | DNI del recurso | double 
| RecursoHoras | codigoRecursoHoras | Identificador único del recursoHora | String 
| RecursoHoras | horas | horas trabajadas por un recurso en un período | String |

## Notas Adicionales

No se detallan notas adicionales.

---

**Versión:** 1.0  
**Estado:** Borrador
