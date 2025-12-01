# Especificaciones de APIs Externas

Este documento detalla los contratos de interfaz (API Contracts) que el **Módulo de Finanzas** consume para operar. Nuestro sistema actúa como un agregador que procesa información de *PSA Core (MuleSoft)* y del *Módulo de Carga de Horas (Squad 5)*.

## 1. PSA Core (MuleSoft)

Estas APIs proveen los datos maestros de la organización.

### 1.1. Recursos (Empleados)

**Endpoint:** GET /recursos-api/1.0.1/m/recursos
**Descripción:** Obtiene el listado maestro de empleados de la empresa, incluyendo su rol asignado.
**Uso en Finanzas:** Permite identificar quién cargó horas y asociarlo con un costo según su rol.

[
  {
    "id": "ff14a491-e26d-4092-86ea-d76f20c165d1",
    "nombre": "Martin",
    "apellido": "Garcia",
    "dni": "33834234",
    "rolId": "1f14a491-e26d-4092-86ea-d76f20c165d1"
  },
  {
    "id": "2e6ecd47-fa18-490e-b25a-c9101a398b6d",
    "nombre": "Lucia",
    "apellido": "Perez",
    "dni": "33834235",
    "rolId": "1f14a491-e26d-4092-86ea-d76f20c165d1"
  }
]


### 1.2. Proyectos

**Endpoint:** GET /proyectos-api/1.0.0/m/proyectos
**Descripción:** Listado de proyectos activos en la organización.
**Uso en Finanzas:** Necesario para listar los proyectos en los reportes de costos y rentabilidad.

[
  {
    "id": "a6e2167f-67a1-4f60-b9e9-6bae7bc3a15",
    "nombre": "Sistema de Gestión de Inventarios",
    "descripcion": "Sistema para control de productos, stock y reportes."
  },
  {
    "id": "0d4e3470-4dc8-4fda-a08f-bb822cb9fc7f",
    "nombre": "Sistema de Gestión de Proyectos",
    "descripcion": "Herramienta para planificar y asignar tareas."
  }
]


### 1.3. Roles y Seniority

**Endpoint:** GET /roles-api/1.0.0/m/roles
**Descripción:** Catálogo de puestos de trabajo y niveles de experiencia.
**Uso en Finanzas:** Es la entidad base a la cual nosotros le asignamos un valor monetario (Costo por Hora) en nuestra base de datos local.

[
  {
    "id": "1f14a491-e26d-4092-86ea-d76f20c165d1",
    "nombre": "Desarrollador",
    "experiencia": "Senior"
  },
  {
    "id": "3e6ecd47-fa18-490e-b25a-c9101a398b6d",
    "nombre": "Desarrollador",
    "experiencia": "Semi-Senior"
  }
]


### 1.4. Clientes (Disponible en Ecosistema)

**Descripción:** Datos de los clientes a quienes se les factura.

[
  { "id": 1, "razon social": "FIUBA", "CUIT": "20-12345678-2" },
  { "id": 3, "razon social": "Macro", "CUIT": "20-12345678-3" }
]


## 2. Módulo de Carga de Horas (Squad 5)

API desarrollada por la Squad 5 para exponer la imputación de horas.

### 2.1. Horas por Proyecto y Mes

**Endpoint:** GET /resources-time-by-project-id-year-and-month/{projectId}/{YYYY-MM-DD}
Host: https://tpg-squad-5-2025-2c.onrender.com
**Descripción:** Devuelve la suma total de horas que cada recurso trabajó en un proyecto específico durante un mes.
**Uso en Finanzas:** Es el input principal del motor de cálculo CalculadoraCostoProyecto. Multiplicamos horasdelMes * Costo Vigente del Rol.

[
  {
    "idRecurso": "2e6ecd47-fa18-490e-b25a-c9101a398b6d",
    "horasdelMes": 17,
    "rolId": "1f14a491-e26d-4092-86ea-d76f20c165d1"
  },
  {
    "idRecurso": "ff14a491-e26d-4092-86ea-d76f20c165d1",
    "horasdelMes": 21,
    "rolId": "1f14a491-e26d-4092-86ea-d76f20c165d1"
  }
]
