# Implementación de Operaciones CRUD en Base de Datos NoSQL

Como desarrollador senior, debes implementar operaciones CRUD en una base de datos NoSQL, utilizando MongoDB. Además, debes aplicar y explicar los principios del Teorema CAP y el modelo BASE en el contexto de sistemas distribuidos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Domina las Operaciones CRUD y los Principios de CAP y BASE |
| **Nivel** | senior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

La Fase 1 (Configuración del Entorno y Conexión a MongoDB) fue retirada del reto y no se entregará.

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de verificación antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 2: Implementación de Operaciones CRUD

**Objetivo:** Implementar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en MongoDB.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Implementa las operaciones CRUD en MongoDB utilizando el lenguaje de programación que estés utilizando.
- Asegúrate de que las operaciones CRUD funcionen correctamente y manejen posibles errores.
- Documenta las operaciones CRUD implementadas y cómo manejar errores.

**Entregable:** Código fuente que implementa las operaciones CRUD en MongoDB, junto con documentación que describa las operaciones y cómo manejar errores.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que las operaciones CRUD son fundamentales para interactuar con una base de datos.
- Manejo de errores es crucial para asegurar la robustez de tu aplicación.

</details>

### Fase 3: Aplicación de los Principios CAP y BASE

**Objetivo:** Aplicar y explicar los principios del Teorema CAP y el modelo BASE en el contexto de sistemas distribuidos.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Explicar cómo se configura `writeConcern` y `readConcern` para demostrar consistencia fuerte vs. eventual.
- Incluir ejemplos de cómo la aplicación maneja particionamiento (ejemplo: fallo de réplica).
- Referenciar los casos de aceptación `should_handle_strong_consistency` y `should_handle_eventual_consistency_when_reading_after_write`.

**Entregable:** Documentación técnica que describe cómo se aplican los principios CAP y BASE en la implementación, incluyendo ejemplos de configuración de consistencia fuerte y eventual en MongoDB.

<details>
<summary>Pistas de conocimiento</summary>

- El Teorema CAP establece que es imposible garantizar simultáneamente consistencia, disponibilidad y tolerancia a particiones en un sistema distribuido.
- El modelo BASE describe cómo las bases de datos NoSQL pueden ofrecer disponibilidad y rendimiento a costa de una consistencia eventual.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las operaciones CRUD y los principios CAP y BASE?
- **paraQueSirve**: ¿Para qué sirven las operaciones CRUD y los principios CAP y BASE en el contexto de sistemas distribuidos?
- **comoSeUsa**: ¿Cómo se utilizan las operaciones CRUD en MongoDB?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar operaciones CRUD en MongoDB y cómo se manejan?
- **queDecisionesImplica**: ¿Qué decisiones de diseño implica la aplicación de los principios CAP y BASE en un sistema distribuido?

## Criterios de Evaluacion

- Configuración exitosa del entorno y conexión a MongoDB.
- Implementación correcta de operaciones CRUD en MongoDB.
- Documentación clara y concisa de las operaciones CRUD y manejo de errores.
- Aplicación y explicación correcta de los principios CAP y BASE en el contexto de sistemas distribuidos.
- Documentación clara y concisa de la aplicación de los principios CAP y BASE en la aplicación.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f2 — Implementación de Operaciones CRUD | Implementación de operaciones CRUD con manejo de errores específicos de MongoDB | `src/main/java/infrastructure/adapter/ProductRepository.java:ProductRepository` | Las operaciones CRUD están implementadas y probadas con casos de aceptación.; Los errores de MongoDB (ejemplo: duplicados, documentos no encontrados) se manejan explícitamente.; La consistencia eventual se demuestra en al menos un caso de aceptación. | — | — |
| f2 — Implementación de Operaciones CRUD | Encapsulamiento de lógica de negocio para operaciones CRUD | `src/main/java/application/service/ProductService.java:ProductService` | Las operaciones CRUD están implementadas y probadas con casos de aceptación.; Los errores de MongoDB (ejemplo: duplicados, documentos no encontrados) se manejan explícitamente.; La consistencia eventual se demuestra en al menos un caso de aceptación. | — | — |
| f3 — Aplicación de los Principios CAP y BASE | Configuración de consistencia fuerte y eventual en MongoDB para demostrar CAP y BASE | `src/main/java/infrastructure/config/ConsistencyConfigurator.java:ConsistencyConfigurator` | La documentación explica claramente los trade-offs entre consistencia y disponibilidad en MongoDB.; Se demuestra cómo la aplicación maneja particionamiento y eventual consistencia. | — | — |

Fases retiradas de este reto: f1 — owner-incomplete.

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| desconoce cap Y base, consistencia fuerte y eventual, maneja Mongo, casandra, reddis | `src/test/java/acceptance/f2/AcceptanceTest.java` > should_handle_eventual_consistency_when_reading_after_write | Restriccion no verificada en `src/test/java/acceptance/f2/AcceptanceTest.java` > should_handle_eventual_consistency_when_reading_after_write |
| desconoce cap Y base, consistencia fuerte y eventual, maneja Mongo, casandra, reddis | chequeo estatico (code): exige `eventualConsistency`, `writeConcern`, `readConcern` | Restriccion no verificada en chequeo estatico (code): exige `eventualConsistency`, `writeConcern`, `readConcern` |

## Verificacion

Ejecuta este comando; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*