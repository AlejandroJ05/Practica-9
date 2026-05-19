# Informe Técnico de Análisis de Código - Proyecto SpringUMA

## 1. Resumen Ejecutivo
Se ha realizado un análisis exhaustivo del proyecto SpringUMA utilizando como referencia las guías de codificación de Java 21+ y los principios de arquitectura limpia. El proyecto presenta una base sólida pero requiere modernización en el uso de características recientes de Java y una mejor separación de responsabilidades.

## 2. Cumplimiento de Guías de Codificación (JAVA_CODING_GUIDELINES.md)

### 2.1. Uso de Records (DTOs)
- **Estado:** Incumplido.
- **Hallazgo:** El sistema utiliza entidades JPA directamente en los controladores. No se han identificado DTOs (Data Transfer Objects).
- **Mejora:** Implementar `record` para la transferencia de datos en los endpoints de los controladores para asegurar inmutabilidad y reducir el "boilerplate".

### 2.2. Optional vs null
- **Estado:** Mejora requerida.
- **Hallazgo:** Se han encontrado múltiples comprobaciones manuales de `null` en controladores (`MedicoController`, `PacienteController`) y servicios (`ImagenService`).
- **Mejora:** Los métodos de los repositorios y servicios deben devolver `Optional<T>` para forzar el manejo explícito de la ausencia de valores.

### 2.3. Try-with-Resources
- **Estado:** Mejora requerida.
- **Hallazgo:** En `ImageUtils.java`, el cierre de recursos se realiza de forma manual o se ignora en bloques `catch`.
- **Mejora:** Utilizar la sentencia `try-with-resources` para asegurar el cierre automático de `ByteArrayOutputStream` y otros recursos `AutoCloseable`.

### 2.4. Javadoc y Documentación
- **Estado:** Incumplido.
- **Hallazgo:** La mayoría de las clases y métodos públicos carecen de documentación Javadoc.
- **Mejora:** Documentar todos los endpoints y métodos de servicio siguiendo el estándar definido en las guías.

### 2.5. Inmutabilidad y `final`
- **Estado:** Mejora requerida.
- **Hallazgo:** Muchos campos en servicios y controladores no están marcados como `final`, a pesar de no cambiar tras la inyección de dependencias.
- **Mejora:** Utilizar inyección por constructor y marcar los campos como `final`.

## 3. Aspectos de Mejora Técnica (Análisis Punto 5)

### 3.1. Arquitectura en Capas
- **Problema:** Los controladores manejan directamente las entidades JPA. Esto acopla la capa de presentación con la de persistencia.
- **Solución:** Introducir una capa de DTOs y mapeadores (MapStruct o manual).

### 3.2. Manejo de Excepciones
- **Problema:** Uso extensivo de bloques `try-catch` genéricos que devuelven `internalServerError`.
- **Solución:** Implementar un `@ControllerAdvice` global para manejar excepciones de forma centralizada y devolver mensajes de error estructurados.

### 3.3. Observabilidad
- **Problema:** La lógica de métricas (Micrometer) está mezclada con la lógica de negocio en `MedicoController`.
- **Solución:** Utilizar aspectos (`@Around`, `@Timed`) o decoradores para separar la instrumentación del negocio.

### 3.4. Pruebas Automatizadas
- **Problema:** Aunque existen pruebas de integración, la cobertura de pruebas unitarias puras (sin levantar el contexto de Spring) es baja.
- **Solución:** Aumentar los tests unitarios para los servicios y utilidades.

## 4. Plan de Acción Inmediato
1.  **Refactorizar utilidades:** Aplicar `try-with-resources` en `ImageUtils`.
2.  **Introducir Optional:** Modificar `MedicoService` y `PacienteService` para devolver `Optional`.
3.  **Modernizar controladores:** Reemplazar comprobaciones `null` por el flujo de `Optional`.
4.  **Añadir Javadoc:** Documentar los componentes críticos identificados en `AGENTS.md`.
