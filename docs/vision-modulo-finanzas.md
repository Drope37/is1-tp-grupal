# Visión del Módulo Finanzas

## Información del Squad

| Campo 	               | Valor      |
|--------------------------|------------|
| **Squad** 			   | squad 1    |
| **Módulo asignado** 	   | Finanzas   |
| **Fecha de creación**    | 18/10/2025 |
| **Última actualización** | 29/11/2025 |


## Resumen Ejecutivo

El módulo de Finanzas tiene como propósito central permitir el registro, seguimiento y análisis financiero de los proyectos y productos gestionados dentro del sistema. A través de este módulo, los usuarios podrán cargar y mantener actualizada la información relacionada con los costos operativos, licencias, infraestructura y mano de obra, así como también los ingresos derivados de ventas, implementaciones o servicios asociados.

Su función principal es brindar una visión completa de la rentabilidad de los proyectos, integrando los datos económicos con la información operativa existente en el sistema. Esto permitirá generar reportes de costos e ingresos consolidados por período y por proyecto, ayudando a los gerentes y responsables del área a evaluar la eficiencia, planificar presupuestos y tomar decisiones estratégicas basadas en datos reales.

Además, el módulo contempla la posibilidad de configurar costos por vigencias, evitando cargas repetitivas y facilitando la gestión de tarifas diferenciadas por seniority o por tipo de recurso. De este modo, se convierte en una herramienta clave para la gestión financiera integral dentro del ecosistema de la organización.

## Funcionalidades Principales

### Funcionalidades Core
- Consultar costos de mano de obra en los proyectos
- Registrar costos de hora segmentados por nivel de seniority
- Consultar costos por proyecto
- Consultar costos por mes
- Registrar costos asociados a licencias, infraestructura, etc. (no asociados a M.O.)
- Registrar ingreso por contratación de algún producto
- Registrar ingreso por pagos de implementaciones de un producto
- Registrar tipos de ingresos por implementación (fixed price/ Time & material)

### Funcionalidades Secundarias
- Consulta de rentabilidad de proyectos
- Configuración de costos por vigencias

## Interacciones con Otros Módulos

El módulo tendrá interacción directa con el módulo de Carga de Horas, ya que dicha integración resulta fundamental para el cálculo de los costos por proyecto. Las horas registradas por los recursos constituirán la base de información sobre la cual se determinarán los costos de mano de obra.

### Módulos que Consumen este Módulo
| Módulo | Tipo de Interacción | Descripción |
|--------|---------------------|-------------|
| Gestión Carga de Horas | API (REST) | Consume la consulta de costos mensuales para mostrar el valor monetario de las horas cargadas |

### Módulos que este Módulo Consume
| Módulo | Tipo de Interacción | Descripción |
|--------|-------------------|-------------|
| Gestión Carga de Horas | API (REST) | Se consume información de horas cargadas por proyecto y recurso para calcular el costo de mano de obra |
| Gestión de Recursos (Externo) | API (REST) | Se consume el listado de empleados, roles y seniorities para asociar tarifas |
| Gestión de Proyectos (Externo) | API (REST) | Se consume el listado de proyectos activos para imputar costos e ingresos |

## Consideraciones Técnicas

La información del módulo de gestión de carga de horas debe estar disponible para cuando se requiera por parte del módulo financiero.

### Tecnologías Principales
- **Backend:** Java 17, Spring Boot
- **Frontend:** React, TailwindCSS
- **Base de Datos:** PostgreSQL (NeonDB) con acceso vía JDBC

### Dependencias Externas
- **API MuleSoft (PSA):** Fuente de verdad para Proyectos y Recursos
- **API Squad 5:** Fuente de verdad para las Horas trabajadas

## Notas Adicionales

El módulo maneja su propia persistencia para las tarifas (costo_roles), pero no persiste datos de proyectos ni empleados, actuando como un agregador de información financiera sobre entidades externas

---

**Versión:** 1.0  
**Estado:** Aprobado
