# Minuta de Reunión - Relevamiento con Gerente de Operaciones (Fernando Soluzzia)

## Información de la Reunión

| Campo | Valor |
|-------|-------|
| **Fecha de convocatoria** | 25/09/2025 |
| **Hora de convocatoria** | 20:00 |
| **Fecha de reunión** | 25/09/2025 |
| **Hora de inicio** | 20:04 |
| **Hora de finalización** | 20:58 |
| **Lugar** | Virtual - Zoom |
| **Modalidad** | Remota |
| **Duración** | 54 minutos |
| **Redactor** | Pedro Miguel |

## Asistentes

| Nombre | Rol | Asistencia |
|--------|-----|------------|
| Fernando Soluzzia | Gerente de Operaciones (PSA) | ✅ Presente |
| Esteban Davila | Desarrollador | ✅ Presente |
| Agustín Dubovitsky | Desarrollador | ✅ Presente |
| Cristian Ledesma | Desarrollador | ✅ Presente |
| Pedro Miguel | Desarrollador | ✅ Presente |
| Matías Ponce | Desarrollador | ✅ Presente |

## Resumen Ejecutivo

La reunión tuvo como objetivo relevar los principales problemas y necesidades del área de Operaciones de PSA, con foco en los procesos de gestión de proyectos, soporte al cliente e implementaciones. El Gerente Soluzzia expuso con claridad que la mayor problemática actual es la **falta de predictibilidad en los proyectos**, lo que genera demoras, penalidades económicas y escalaciones internas.

Se identificó la necesidad de contar con un **sistema unificado de gestión de proyectos** que permita monitorear riesgos, medir métricas de cumplimiento y detectar desvíos a tiempo. También se mencionó la importancia de mejorar la trazabilidad de las tareas y las cargas horarias para evaluar costos, rentabilidad y eficiencia. Además, se expusieron problemas en el área de soporte, como la falta de estandarización en la recepción de reclamos y la necesidad de implementar un sistema de tickets con SLAs definidos. 

## Agenda Previa

- [x] Relevamiento de problemas de gestión de proyectos
- [x] Riesgos y métricas de seguimiento
- [x] Necesidades en el área de soporte
- [x] Problemas en implementación de sistemas

## Detalle de la Minuta

### 1. Problemas en gestión de proyectos
- Fuerte falta de **predictibilidad** en fechas de entregas.
- Las demoras generan problemas en cadena: afectan otros proyectos y relaciones con clientes.
- No hay un sistema estandarizado de gestión de proyectos; algunos usan Excel, otros Jira.
- Se necesita una herramienta que:
  - Establezca un modelo de trabajo uniforme.
  - Permita escalar personal según prioridades.
  - Genere alertas tempranas de desvíos.

### 2. Gestión de riesgos
- Se quiere implementar una **matriz de riesgos** por proyecto basada en:
  - **Probabilidad** (0 a 1)
  - **Impacto** (0 a 1)
  - **Exposición** = probabilidad × impacto
- Cada líder de proyecto deberá cargar semanalmente sus riesgos y sus valores.
- Se esperan alertas automáticas ante:
  - Riesgos con exposición alta.
  - Riesgos que aumentan su exposición semana a semana.
- No reportar riesgos que se materialicen podría ser causal de despido.

### 3. Métricas e iteraciones
- Soluzzia quiere imponer una **metodología ágil con iteraciones cortas**.
- Métricas deseadas:
  - Velocidad del equipo (puntos completados por iteración).
  - Cumplimiento de compromisos por iteración.
  - Cantidad de PRs por desarrollador.
- Objetivo: obtener visibilidad sobre el desempeño de equipos y personas.

### 4. Soporte técnico
- Actualmente no hay sistema de tickets centralizado.
- Los clientes reportan problemas por múltiples canales (mail, WhatsApp, llamadas).
- Se necesita una **plataforma de tickets** con:
  - Historial de reclamos.
  - Clasificación por tipo (consulta/error).
  - Severidad (S1 a S4).
  - SLA diferenciados según tipo de cliente y severidad.
  - Reportes sobre performance del soporte respecto a SLA.
- Se quiere medir cuántas horas dedica cada ingeniero a cada ticket, para evaluar costos.

### 5. Implementaciones
- Similar a los proyectos de desarrollo: falta de visibilidad sobre demoras, costos y calidad.
- Se desea:
  - Conocer cuánto tiempo insumen las implementaciones.
  - Detectar ajustes recurrentes entre clientes.
  - Registrar métricas de desempeño y errores.
- Se espera que muchas de estas implementaciones incluyan desarrollos a medida.

### 6. Infraestructura
- Uso de AWS, sin servidores on-premise.
- No se considera una prioridad para el TPG trabajar sobre esta área.

## Compromisos Asumidos

| Responsable | Compromiso | Fecha límite | Estado |
|-------------|------------|--------------|--------|
| Pedro Miguel | Elaborar minuta de reunión | 06/10/2025 | Completado |
| Squad | Analizar requisitos funcionales derivados de la entrevista | - | Pendiente |
| Fernando Soluzzia | Enviar ejemplo de reporte de métricas | - | Pendiente |

## Material Complementario

### Documentos y Recursos
- Grabación de la reunión

### Detalles Adicionales
- Se mencionó que habrá reuniones complementarias con:
  - **Maximiliano Gandt**, líder de proyectos.
  - **Augusto Aguanti**, gerente de soporte.

## Próximos Pasos

- [ ] Definir el alcance del módulo de gestión de proyectos - Responsable: Squad - Fecha: A definir
- [ ] Armar propuesta de solución para soporte técnico - Responsable: Squad - Fecha: A definir
- [ ] Reunirse con líder de proyectos (Maximiliano Dant) - Responsable: Squad - Fecha: A definir

## Próxima Reunión

| Campo | Valor |
|-------|-------|
| **Fecha propuesta** | A definir |
| **Hora propuesta** | A definir |
| **Lugar** | Virtual - Zoom |
| **Temas a tratar** | Validación de requerimientos; definición del MVP |

## Observaciones Adicionales

- Fernando remarcó que la solución que espera no es única de PSA y que podría generalizarse como un sistema de gestión de proyectos y soporte para empresas similares.
- Se priorizará el desarrollo de módulos relacionados con operaciones según decisión próxima del CEO.

---

**Fecha de creación:** 06/10/2025
**Última actualización:** 06/10/2025
