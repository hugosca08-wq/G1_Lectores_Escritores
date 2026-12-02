# BITÁCORA SCRUM
## Proyecto: Sistema de Lectores y Escritores

### 1. Introducción

Esta bitácora recoge el trabajo realizado durante el desarrollo del proyecto Sistema de Lectores y Escritores por los tres integrantes del equipo: Alonso, Hugo y Sergio.

Para organizar el desarrollo se ha utilizado Trello, dividiendo el proyecto en tareas y subtareas asignadas individualmente. Cada integrante ha trabajado en diferentes partes del sistema y posteriormente se han integrado las distintas implementaciones.

En este documento se detallan las aportaciones individuales, las tareas realizadas, los problemas encontrados y las soluciones aplicadas.

### 2. Integrantes del equipo

- **Alonso (A):** análisis del problema de inanición, equidad y monitorización del sistema.
- **Hugo (H):** implementación de los hilos lectores y escritores, integración, pruebas y documentación.
- **Sergio (SF):** diseño e implementación del sistema de sincronización y del gestor de acceso compartido.

---

### 3. Aportaciones individuales

#### 3.1. Alonso (A)

Alonso se ha encargado principalmente del análisis del problema de inanición, de la equidad en el acceso a la base de datos y de la supervisión del estado interno del sistema.

Las tarjetas asignadas a Alonso en Trello son:

- **1.1. Analizar el problema y el riesgo de inanición:** estudiar el problema que puede provocar que los escritores permanezcan esperando mientras siguen entrando lectores.
- **1.2. Elegir las herramientas de concurrencia de Java:** analizar los mecanismos de sincronización necesarios para controlar el acceso al recurso compartido.
- **1.3. Diseñar la API de GestorAcceso y el reparto del trabajo:** establecer cómo se solicitará y liberará el acceso y organizar las responsabilidades.
- **3. Analizar el problema de inanición:** identificar las situaciones en las que los escritores pueden quedarse esperando.
- **3.1. Implementar un sistema de acceso equitativo:** trabajar en un mecanismo que evite la inanición de los escritores.
- **3.2. Comprobar la prevención de inanición:** realizar comprobaciones para verificar que los escritores pueden acceder al recurso.
- **3.3. Evaluar los resultados y documentar la equidad:** analizar el comportamiento del sistema y registrar los resultados.
- **6.1. Crear el hilo monitor:** desarrollar el hilo encargado de supervisar el estado del sistema.
- **6.2. Mostrar la información de concurrencia:** mostrar los datos de los lectores y escritores durante la ejecución.
- **6.3. Integrar y comprobar el monitor:** verificar que el monitor funciona correctamente junto al resto de hilos.

**Aportación principal:** análisis de la inanición, mejora de la equidad y desarrollo de la monitorización del sistema de concurrencia.

#### 3.2. Sergio (SF)

Sergio se ha encargado principalmente del diseño y la implementación del mecanismo de sincronización que controla el acceso a la base de datos compartida.

Las tarjetas asignadas a Sergio en Trello son:

- **1. Diseño del sistema de sincronización:** establecer la organización general del mecanismo de control de acceso.
- **2. Implementación del gestor de acceso compartido:** desarrollar la parte encargada de coordinar los accesos de lectores y escritores.
- **2.1. Bloqueo base y acceso de lectura concurrente:** implementar el mecanismo que permite que varios lectores accedan simultáneamente.
- **2.2. Acceso exclusivo de escritura:** garantizar que un escritor pueda modificar los datos sin interferencias de otros hilos.
- **2.3. Equidad (modo justo) y métodos de estado:** trabajar en el acceso justo y en los métodos que permiten consultar el estado del sistema.

**Aportación principal:** desarrollo del sistema de sincronización, control de los bloqueos y gestión del acceso compartido.

#### 3.3. Hugo (H)

Hugo se ha encargado principalmente de la implementación de los hilos lectores y escritores, de la integración del programa, de las pruebas y de la documentación del código.

Las tarjetas asignadas a Hugo en Trello son:

- **4. Implementación de los hilos lectores:** desarrollar los hilos encargados de consultar la base de datos.
- **4.1. Crear y lanzar los 6 hilos lectores:** configurar y poner en funcionamiento los seis lectores.
- **4.2. Implementar el ciclo de lectura con el gestor de acceso:** integrar las operaciones de lectura con el mecanismo de sincronización.
- **4.3. Mensajes, contador y cierre limpio de los lectores:** controlar los mensajes de ejecución, contabilizar las lecturas y finalizar correctamente los hilos.
- **5. Implementación de los hilos escritores:** desarrollar los hilos encargados de modificar la base de datos.
- **5.1. Base de datos compartida:** trabajar en la estructura de datos utilizada por los hilos.
- **5.2. Clase Escritor con acceso exclusivo:** implementar el comportamiento de los escritores y su acceso exclusivo.
- **5.3. Integración en Main y medición de espera:** integrar los escritores en el programa principal y medir sus tiempos de espera.
- **7. Integración y pruebas del programa:** comprobar que todas las partes funcionan correctamente juntas.
- **7.1. Integrar las clases y comprobar que compila:** revisar la integración y la compilación del proyecto.
- **7.2. Pruebas de concurrencia en modo justo e injusto:** ejecutar pruebas para comparar los dos modos de funcionamiento.
- **7.3. Recoger resultados y cerrar la entrega:** recopilar los resultados obtenidos y preparar la entrega.
- **8. Documentación del código con Javadoc:** documentar las clases y métodos del proyecto.
- **8.1. Javadoc de GestorAcceso y BaseDatos:** generar la documentación de estas clases.
- **8.2. Javadoc de Escritor, lectores y Main:** documentar las clases relacionadas con la ejecución.
- **8.3. Generación y revisión de la documentación:** generar y revisar la documentación técnica.

**Aportación principal:** implementación de lectores y escritores, integración del programa, pruebas de concurrencia y documentación del código.

---

### 4. Registro diario de trabajo

Las fechas se completarán según las jornadas reales en las que se realizaron las tareas.

#### Jornada 1 - [25/11/2026]

**Actividades realizadas:**
- Diseño del sistema de sincronización.
- Análisis del problema de lectores y escritores.
- Selección de las herramientas de concurrencia de Java.
- Diseño de la estructura de `GestorAcceso`.

**Aportaciones:**
- Alonso: análisis del problema de inanición y elección de herramientas.
- Sergio: diseño del sistema de sincronización.
- Hugo: colaboración en la organización de las clases y el reparto de tareas.

#### Jornada 2 - [25/11/2026]

**Actividades realizadas:**
- Implementación del gestor de acceso compartido.
- Configuración de los bloqueos de lectura y escritura.
- Implementación de los hilos lectores y escritores.

**Aportaciones:**
- Alonso: análisis de la equidad y prevención de inanición.
- Sergio: implementación del gestor de acceso y los bloqueos.
- Hugo: implementación de lectores y escritores.

#### Jornada 3 - [02/12/2026]

**Actividades realizadas:**
- Integración de las clases en el programa principal.
- Pruebas de concurrencia en modo justo e injusto.
- Comprobación del funcionamiento de los lectores y escritores.

**Aportaciones:**
- Alonso: comprobación de la equidad y análisis de los resultados.
- Sergio: revisión del funcionamiento del mecanismo de sincronización.
- Hugo: integración de las clases y realización de pruebas.

#### Jornada 4 - [02/12/2026]

**Actividades realizadas:**
- Implementación del hilo monitor.
- Revisión de los resultados de las pruebas.
- Generación de documentación mediante Javadoc.
- Preparación de la memoria técnica y la bitácora Scrum.

**Aportaciones:**
- Alonso: desarrollo y comprobación del monitor.
- Sergio: revisión del gestor de acceso y su funcionamiento.
- Hugo: documentación del código y preparación de la entrega.

---

### 5. Problemas encontrados y soluciones aplicadas

| Problema encontrado | Solución aplicada |
|---|---|
| Posible inanición de los escritores por la entrada continua de lectores

### 6. Evolución del Sprint Backlog

#### 6.1. Planificación inicial del Sprint

Al comienzo del Sprint, el equipo organizó el trabajo en Trello y dividió el proyecto en diferentes tareas para repartir las responsabilidades entre Alonso, Hugo y Sergio.

Las principales tareas planificadas fueron:

1. Diseño del sistema de sincronización.
2. Implementación del gestor de acceso compartido.
3. Análisis del problema de inanición y prevención de esperas indefinidas.
4. Implementación de los hilos lectores.
5. Implementación de los hilos escritores.
6. Creación e integración del hilo monitor.
7. Integración y pruebas del programa.
8. Documentación del código mediante Javadoc.
9. Elaboración de la memoria técnica y la bitácora Scrum.

Cada tarea se dividió en subtareas más pequeñas para facilitar su desarrollo y seguimiento.

#### 6.2. Seguimiento del Sprint

Para controlar la evolución del trabajo se utilizó el tablero de Trello, organizado en las siguientes listas:

- **Product Backlog:** tareas pendientes de comenzar.
- **En proceso:** tareas que se están realizando.
- **En revisión / Testing:** tareas que necesitan ser revisadas o probadas.
- **Hecho:** tareas finalizadas.
- **Bitácora:** documentación del seguimiento del proyecto.

En la revisión del tablero se observó que la mayor parte del trabajo de implementación se encontraba completada y que las últimas tareas estaban relacionadas con la documentación del proyecto.

Según el estado mostrado en las capturas del tablero:

- **Hecho:** 36 tarjetas.
- **En proceso:** 0 tarjetas.
- **En revisión / Testing:** 0 tarjetas.
- **Product Backlog:** 0 tarjetas.

Estas cantidades corresponden al estado del tablero en el momento de realizar la captura y pueden actualizarse si se producen nuevos cambios.

#### 6.3. Cambios realizados durante el Sprint

Durante el desarrollo se fueron dividiendo las tareas principales en subtareas para organizar mejor el trabajo.

Entre los cambios y ampliaciones realizados destacan:

- Separación de la implementación del gestor de acceso en diferentes tareas de sincronización.
- División del trabajo de lectores y escritores en subtareas específicas.
- Incorporación de pruebas para comparar el modo justo y el modo injusto.
- Añadido de un hilo monitor para observar el estado interno del sistema.
- Incorporación de tareas específicas de documentación mediante Javadoc.
- Creación de tareas para elaborar la memoria técnica y registrar el trabajo mediante la bitácora Scrum.

Estos cambios permitieron organizar mejor las responsabilidades y comprobar el progreso de cada integrante.

#### 6.4. Revisión final de la documentación

Antes de finalizar el proyecto se revisan los documentos principales para comprobar que contienen la información necesaria.

**MEMORIA.md**

- Incluye la introducción y los objetivos del proyecto.
- Explica el problema de lectores y escritores.
- Describe las clases principales del programa.
- Documenta el funcionamiento de los mecanismos de sincronización.
- Explica el hilo monitor y las pruebas realizadas.

**BITACORA_SCRUM.md**

- Identifica a los tres integrantes: Alonso, Hugo y Sergio.
- Recoge las aportaciones individuales.
- Registra las tareas realizadas durante el desarrollo.
- Incluye los problemas encontrados y las soluciones aplicadas.
- Describe la evolución del Sprint Backlog.

Una vez revisados ambos documentos, se comprueba que están guardados en el repositorio de GitHub y que forman parte de la entrega final.

#### 6.5. Conclusión del Sprint

El Sprint ha permitido completar la implementación del sistema de lectores y escritores, incluyendo los mecanismos de sincronización, la prevención de inanición, los hilos lectores y escritores y el monitor de concurrencia.

La organización mediante Trello ha facilitado el reparto de tareas entre los tres integrantes y el seguimiento de su estado.

Finalmente, la elaboración de la memoria técnica y la bitácora Scrum permite documentar tanto el funcionamiento del programa como el trabajo realizado por el equipo.