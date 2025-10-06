# Minuta de Reunión - [TÍTULO DE LA REUNIÓN]

## Información de la Reunión

| Campo | Valor |
|-------|-------|
| **Fecha de convocatoria** | [DD/MM/YYYY] |
| **Hora de convocatoria** | [HH:MM] |
| **Fecha de reunión** | [02/10/2025] |
| **Hora de inicio** | [20:15] |
| **Hora de finalización** | [20:45] |
| **Lugar** | [Virtual] |
| **Modalidad** | [Remota] |
| **Duración** | [0,5 horas] |
| **Redactor** | [Squad 1 PSA] |

## Asistentes

| Nombre | Rol | Asistencia |
|--------|-----|------------|
| Augusto Aguanti | Jefe de Soporte | ✅ Presente |
| Cristian Ledesma | Desarrollador | ✅ Presente |
| Matías Ponce | Desarrollador | ✅ Presente |
| Agustín Dubovitsky Otero | Desarrollador | ✅ Presente |
| Esteban Dávila | Desarrollador | ✅ Presente |
| Pedro Miguel | Desarrollador | ✅ Presente |

## Resumen Ejecutivo

Augusto Aguanti describe la organizacion actual del soporte (Nivel 1, 2 y 3) y los principales problemas operativos que enfrenta hoy en PSA: dificultad para identificar rapidamente la version y customizaciones del cliente que llega a soporte, reproduccion de incidentes, falta de trazabilidad entre tickets y proceso de desarrollo, y ausencia de medicion del costo real de los fixes. Dispone las caracteristicas que necesita en una herramienta de tickets que automatice la captura del contexto del cliente, registre las interacciones, permita visualizarlos segun multiples criterios, siendo el mas destable tiempo restante para incumplir acuerdos SLA.

## Agenda Previa

- [ ] [Punto 1 de la agenda]
- [ ] [Punto 2 de la agenda]
- [ ] [Punto 3 de la agenda]
- [ ] [Punto 4 de la agenda]

## Detalle de la Minuta

### 1. Organización del soporte
* Nivel 1: Atención telefonica / help desk - gestiona las consultas de uso, resoluciones simples.
* Nivel 2: Analistas con mayor experiencia en el producto (algunos provenientes de area de desarrollo) - tratan problemas que exceden el nivel 1
* Nivel 3: Desarrollo - accede al código fuente y entrega fixes en caso correspondiente.

### 2. Falta de contexto automático al abrir un ticket
Actualmente, la version del cliente y sus customizaciones se obtienen manualmente consultando los contratos, esto dificulta identificar el problema y su contexto (version/custom que usa el cliente).
Se desea la estructura para la primera visualización de un ticket: cliente, producto, versión instalada y modulos/customizaciones acopladas.

### 3. Registro de incidentes
Se desea que cada interaccion quede registrada y no pueda alterarse.
Ademas, no existe un mapeo claro entre incidentes y las tareas que se realizan en desarrollo, digase, se desconoce el avance y las horas asociadas.
Se necesita registrar horas de desarrollo asociadas a un incidente para calcular su costo.
Se necesita los campos obligatorios en un ticket: ID, cliente, tipo, prioridad, severidad, SLA asociado, resumen, descripción del problema, archivos adjuntos, historial de interacciones.

### 4. Priorización de tickets
Se necesita ver en todo momento el SLA con cada cliente/ticket, de preferencia la visualizacion de un contador que indique el tiempo restante y listados ordenables segun prioridad / severidad / tiempo disponible.

## Compromisos Asumidos

| Responsable | Compromiso | Fecha límite | Estado |
|-------------|------------|--------------|--------|
| [Nombre] | [Descripción del compromiso] | [DD/MM/YYYY] | [Pendiente/En progreso/Completado] |
| [Nombre] | [Descripción del compromiso] | [DD/MM/YYYY] | [Pendiente/En progreso/Completado] |
| [Nombre] | [Descripción del compromiso] | [DD/MM/YYYY] | [Pendiente/En progreso/Completado] |

## Material Complementario

### Documentos y Recursos
- [Enlace o referencia a documento 1]
- [Enlace o referencia a documento 2]
- [Enlace o referencia a documento 3]

### Detalles Adicionales
[Información adicional, notas técnicas, referencias, o cualquier detalle que complemente la minuta pero que no sea esencial para el resumen principal]

## Próximos Pasos

- [ ] [Acción 1] - Responsable: [Nombre] - Fecha: [DD/MM/YYYY]
- [ ] [Acción 2] - Responsable: [Nombre] - Fecha: [DD/MM/YYYY]
- [ ] [Acción 3] - Responsable: [Nombre] - Fecha: [DD/MM/YYYY]

## Próxima Reunión

| Campo | Valor |
|-------|-------|
| **Fecha propuesta** | 09/10/2025 |
| **Hora propuesta** | [HH:MM] |
| **Lugar** | Virtual |
| **Temas a tratar** | Meeting con Program Manager, Product Owner |

## Observaciones Adicionales

[Espacio para observaciones, comentarios o información adicional relevante]

---

**Fecha de creación:** [06/10/2025]  
**Última actualización:** [06/10/2025]