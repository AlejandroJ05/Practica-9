# AGENTS.md

Este archivo describe los principales "agentes" o componentes lógicos que operan dentro del sistema Springuma (Gestión Hospitalaria).

## Agentes de Negocio

### 1. Gestión de Médicos (MedicoController & MedicoService)
- **Responsabilidad:** Administrar el ciclo de vida de los facultativos.
- **Operaciones:** Registro de nuevos médicos, consulta por ID o DNI, actualización de datos y eliminación.
- **Métricas:** Realiza seguimiento del total de médicos registrados y tiempos de respuesta en consultas.

### 2. Gestión de Pacientes (PacienteController & PacienteService)
- **Responsabilidad:** Gestionar la información de los pacientes y su relación con los médicos.
- **Operaciones:** Alta de pacientes, consulta de pacientes por médico asignado, actualización de perfiles y bajas.

### 3. Gestión de Imágenes Médicas (ImagenController & ImagenService)
- **Responsabilidad:** Procesamiento y almacenamiento de imágenes diagnósticas.
- **Operaciones:** Carga de imágenes (upload) y recuperación para visualización.

### 4. Gestión de Informes (InformeController & InformeService)
- **Responsabilidad:** Generación y gestión de informes médicos asociados a las pruebas realizadas.
- **Operaciones:** Creación, actualización y consulta de informes.

## Agentes de Soporte Técnico

### 1. Motor de Persistencia (JPA & H2)
- **Responsabilidad:** Garantizar la durabilidad de los datos del sistema.
- **Tecnología:** Utiliza Spring Data JPA sobre una base de datos H2.

### 2. Sistema de Monitorización (Actuator & Micrometer)
- **Responsabilidad:** Exponer métricas operativas (Prometheus) y estados de salud del sistema.

### 3. Documentación de API (Springdoc OpenAPI)
- **Responsabilidad:** Generar automáticamente la documentación Swagger para facilitar la integración con clientes externos.
