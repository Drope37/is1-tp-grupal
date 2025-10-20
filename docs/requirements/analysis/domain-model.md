# Modelo de Dominio - [Nombre del Módulo]

## Información del Documento

| Campo | Valor |
|-------|-------|
| **Módulo** | Finanzas |
| **Squad** | Squad 1|
| **Fecha de creación** | 20/10/2025 |
| **Última actualización** | 20/10/2025 |

## Diagrama del Modelo de Dominio

![Domain Model Diagram](../../../images/diagrams/modelo-de-dominio.drawio.svg)

*Diagrama del modelo de dominio para el módulo de finanzas*

## Entidades del Dominio

# Modelo de Dominio

## SLA
- **Descripción:** Define los niveles de servicio acordados con el cliente.
- **Responsabilidades:**  
  - Especificar las condiciones y estándares del servicio.    
- **Atributos principales:** `codSLA`, `valor`, `prioridad`.

## Cliente
- **Descripción:** Solicita proyectos y servicios a PSA.  
- **Responsabilidades:**   
  - Encargar la creación de proyectos.  
- **Atributos principales:** `codigoCliente`, `nombre`, `tipo`, `codSLA`.

## Proyecto
- **Descripción:** Actividades y recursos utilizados para cumplir un objetivo solicitado por un cliente.  
- **Responsabilidades:**  
  - Tener informacion de empleados que trabajan en él.  
  - Generar productos.  
- **Atributos principales:** `codigoProy`, `nombre`, `idCliente`, `tipo`, `presupuesto`, `fechaInicio`, `fechaFinEstim`.

## ReporteDeProy
- **Descripción:** Documento que contiene información relevante sobre el progreso o resultados del proyecto.  
- **Responsabilidades:**    
  - Detallar aspectos y resultados del proyecto.  
  - Contener costos asociados.  
  - Indicar de donde vienen los costos.  
- **Atributos principales:** `codReporte`, `detalles`, `tipo`.

## Costo
- **Descripción:** Representa un gasto asociado a un proyecto o reporte.  
- **Responsabilidades:**  
  - Indicar el valor del costo.  
  - Indicar el tipo del costo. 
- **Atributos principales:** `codigoCosto`, `valor`, `detalles`, `tipo`.

## Producto
- **Descripción:** Resultado que surge de la ejecución de un proyecto.  
- **Responsabilidades:**  
  - Generar ganancias 
- **Atributos principales:** `codigoProd`, `nombre`, `descripcion`, `valor`.

## ReporteRentabilidad
- **Descripción:** Informe que mide la rentabilidad de un producto o proyecto.  
- **Responsabilidades:**   
  - Registrar detalles sobre ingresos y costos de un producto.  
- **Atributos principales:** `codReporte`, `detalles`.

## Ingreso
- **Descripción:** Representa el dinero que entra a la organización a partir de proyectos o productos.  
- **Responsabilidades:**  
  - Indicar el valor del ingreso.  
  - Indicar el tipo del ingreso. 
- **Atributos principales:** `codIngreso`, `valor`, `detalles`, `tipo`.

## Empleado
- **Descripción:** Persona que trabaja en proyectos dentro de la organización.  
- **Responsabilidades:**  
  - Participar en proyectos.  
  - Registrar horas trabajadas.   
- **Atributos principales:** `codigoEmpleado`, `nombre`, `rol`, `pagoXHora`, `horasTrabajadas`, `seniority`.

## Seniority
- **Descripción:** Define el nivel de experiencia y categoría laboral de un empleado.  
- **Responsabilidades:**  
  - Determinar la paga horaria de los empleados.  
  - Clasificar al personal según su experiencia.  
- **Atributos principales:** `nombre`, `pagaHoraria`.


## Relaciones entre Entidades

| Entidad Origen | Relación | Entidad Destino | Descripción |
|----------------|----------|-----------------|-------------|
| Cliente| cero o muchos a un |SLA | los clientes tienen un SLA |
| Cliente | uno a muchos | Proyecto| los clientes encargan proyectos |
| Proyecto| uno a muchos | ReporteDeProyecto | de un proyecto se realizan varios informes del mismo |
| Proyecto | muchos a muchos | Empleado| muchos empleados trabajan en proyectos |
| ReporteDePoryecto | uno a muchos | Costo | el reporte detalla los costos y de donde vienen |
| Producto| uno a muchos | Costo | de un producto surgen varios costos |
| Producto | uno a muhcos | ReporteRentabilidad | cada cierto período de tiempo a un producto se le hace el reporte de rentabilidad|
| Producto | uno a muchos | Ingreso | un producto tiene varios ingresos |
| Empleado | muchos a uno |Seniority| cada empleado tiene un seniority |
| Producto | uno a muchos | Proyecto | de un producto surgen muchos proyectos |
| Proyecto| uno a uno | Ingreso | Un proyecto tiene como ingreso la cantidad que paga el cliente por la realización del mismo |

## Diccionario de Datos

| Entidad | Atributo | Descripción | Tipo Primitivo |
|----------|-----------|-------------|----------------|
| SLA | codSLA | Identificador único del acuerdo de nivel de servicio. | Integer |
| SLA | valor | Valor asociado al nivel de servicio. | double |
| SLA | prioridad | Nivel de prioridad o criticidad del servicio. | String |
| Cliente | codigoCliente | Identificador único del cliente. | Integer |
| Cliente | nombre | Nombre del cliente. | String |
| Cliente | tipo | Tipo o categoría del cliente. | String |
| Cliente | codSLA | Identificador del SLA asociado. | Integer |
| Proyecto | codigoProy | Identificador único del proyecto. | Integer |
| Proyecto | nombre | Nombre del proyecto. | String |
| Proyecto | idCliente | Identificador del cliente que encargó el proyecto. | Integer |
| Proyecto | tipo | Tipo o categoría del proyecto. | String |
| Proyecto | presupuesto | Presupuesto asignado al proyecto. | double |
| Proyecto | fechaInicio | Fecha de inicio del proyecto. | Date |
| Proyecto | fechaFinEstim | Fecha estimada de finalización. | Date |
| ReporteDeProy | codReporte | Identificador único del reporte del proyecto. | Integer |
| ReporteDeProy | detalles | Detalles o comentarios del reporte. | String |
| ReporteDeProy | tipo | Tipo de reporte. | String |
| Costo | codigoCosto | Identificador único del costo. | Integer |
| Costo | valor | Monto del costo. | double |
| Costo | detalles | Descripción o detalle del gasto. | String |
| Costo | tipo | Tipo de costo (material, mano de obra, etc.). | String |
| Producto | codigoProd | Identificador único del producto. | Integer |
| Producto | nombre | Nombre del producto generado. | String |
| Producto | descripcion | Descripción general del producto. | String |
| Producto | valor | Valor económico del producto. | double |
| ReporteRentabilidad | codReporte | Identificador único del reporte de rentabilidad. | Integer |
| ReporteRentabilidad | detalles | Detalles o análisis de la rentabilidad. | String |
| Ingreso | codIngreso | Identificador único del ingreso. | Integer |
| Ingreso | valor | Monto del ingreso generado. | double |
| Ingreso | detalles | Descripción o fuente del ingreso. | String |
| Ingreso | tipo | Tipo de ingreso (venta, servicio, etc.). | String |
| Empleado | codigoEmpleado | Identificador único del empleado. | Integer |
| Empleado | nombre | Nombre del empleado. | String |
| Empleado | rol | Rol o cargo dentro del proyecto. | String |
| Empleado | pagoXHora | Monto que recibe por hora trabajada. | double |
| Empleado | horasTrabajadas | Cantidad de horas trabajadas en el proyecto. | Integer |
| Seniority | nombre | Nombre o nivel del seniority (Junior, Semi, Senior). | String |
| Seniority | pagaHoraria | Monto base por hora correspondiente al nivel. | double |


## Notas Adicionales

No se detallan notas adicionales.

---

**Versión:** 1.0  
**Estado:** Borrador
