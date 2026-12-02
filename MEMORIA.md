# MEMORIA TÉCNICA
## Proyecto: Sistema de Lectores y Escritores

### 1. Introducción

Este proyecto consiste en desarrollar un sistema de concurrencia basado en el problema clásico de lectores y escritores.

El objetivo principal es permitir que varios hilos lectores puedan consultar una base de datos compartida al mismo tiempo, mientras que los hilos escritores necesitan acceso exclusivo para modificar su contenido.

Para controlar el acceso a los datos se utilizan mecanismos de sincronización en Java, evitando que varios hilos realicen operaciones incompatibles simultáneamente.

Además, el proyecto incorpora un sistema de acceso equitativo para evitar que los escritores tengan que esperar indefinidamente debido a la entrada continua de lectores.

### 2. Objetivos del proyecto

Los objetivos principales del proyecto son:

- Implementar el problema de lectores y escritores utilizando hilos en Java.
- Permitir que varios lectores accedan simultáneamente a la información.
- Garantizar que los escritores tengan acceso exclusivo cuando modifiquen los datos.
- Utilizar mecanismos de sincronización para evitar conflictos entre hilos.
- Prevenir la inanición de los escritores mediante un sistema de acceso justo.
- Comparar el comportamiento del sistema con acceso justo e injusto.
- Incorporar un hilo monitor que muestre periódicamente el estado interno del sistema.
- Comprobar el funcionamiento mediante pruebas de concurrencia.

### 3. Descripción del sistema de lectores-escritores

El problema de lectores y escritores consiste en controlar el acceso simultáneo a un recurso compartido, en este caso una base de datos.

En el sistema existen dos tipos de hilos:

**Lectores:**
- Pueden consultar los datos de la base de datos.
- Varios lectores pueden acceder simultáneamente.
- No modifican el contenido de la base de datos.

**Escritores:**
- Pueden modificar los datos de la base de datos.
- Necesitan acceso exclusivo al recurso compartido.
- Mientras un escritor está trabajando, ningún otro lector ni escritor puede acceder a la base de datos.

Para controlar estos accesos se utilizan mecanismos de sincronización, que permiten coordinar los hilos y evitar problemas de concurrencia.

También se busca garantizar la equidad en el acceso para evitar que los escritores permanezcan esperando indefinidamente.

### 4. Estructura general del proyecto

El proyecto está organizado en diferentes clases Java, cada una encargada de una parte del funcionamiento del sistema.

**BaseDatos.java**

Representa el recurso compartido por los lectores y escritores. Contiene la información sobre la que se realizan las operaciones de lectura y escritura.

**Escritor.java**

Implementa el comportamiento de los hilos escritores, que solicitan acceso al recurso compartido para realizar operaciones de escritura.

**GestorAcceso.java**

Se encarga de gestionar la sincronización y controlar el acceso de los diferentes hilos al recurso compartido. Coordina los lectores y escritores mediante mecanismos de bloqueo.

**Main.java**

Contiene el punto de entrada del programa. Se encarga de iniciar los hilos, ejecutar las pruebas de concurrencia y mostrar los resultados obtenidos. También inicia el hilo monitor que informa periódicamente del estado del sistema.

### 5. Documentación de la implementación del proyecto

#### 5.1. Funcionamiento de BaseDatos.java

La clase `BaseDatos` representa la base de datos compartida por todos los hilos del programa.

Está formada por un array de números enteros (`int[] registros`), que almacena los datos que pueden consultar y modificar los hilos.

Sus principales métodos son:

- `BaseDatos(int tamanio)`: crea la base de datos con el número de registros indicado, inicializados a cero.
- `leer(int indice)`: devuelve el valor almacenado en una posición del array.
- `modificar(int indice, int valor)`: modifica el valor de una posición.
- `tamanio()`: devuelve el número total de registros.

Esta clase no realiza directamente la sincronización. La protección del acceso se lleva a cabo mediante la clase `GestorAcceso`.

#### 5.2. Funcionamiento de GestorAcceso.java y control de concurrencia

La clase `GestorAcceso` se encarga de controlar el acceso simultáneo a la base de datos.

Para ello utiliza `ReentrantReadWriteLock`, un mecanismo de sincronización de Java que permite separar los bloqueos de lectura y escritura.

El sistema funciona de la siguiente manera:

- Los lectores utilizan `entrarLectura()` para solicitar acceso y `salirLectura()` para liberarlo.
- Los escritores utilizan `entrarEscritura()` para solicitar acceso exclusivo y `salirEscritura()` para liberarlo.
- Varios lectores pueden acceder simultáneamente.
- Cuando un escritor está trabajando, los demás hilos deben esperar.

También se utiliza `AtomicInteger` para contar los escritores que están esperando.

El gestor permite trabajar en dos modos:

- **Modo justo:** utiliza una cola FIFO para organizar las solicitudes y evitar que los escritores sufran inanición.
- **Modo injusto:** permite comparar el comportamiento del sistema sin garantizar el mismo orden de acceso.

Además, dispone de métodos para consultar el número de lectores activos, los escritores esperando y si existe un escritor trabajando.

#### 5.3. Funcionamiento de Escritor.java y Main.java

**Escritor.java**

La clase `Escritor` extiende de `Thread`, por lo que cada escritor se ejecuta en su propio hilo.

Su funcionamiento consiste en:

1. Esperar un tiempo aleatorio antes de solicitar acceso.
2. Solicitar acceso exclusivo mediante `GestorAcceso`.
3. Seleccionar un registro aleatorio de la base de datos.
4. Leer su valor actual y calcular el nuevo valor sumándole uno.
5. Simular el tiempo necesario para realizar la escritura.
6. Actualizar el registro y liberar el bloqueo.

También registra el número total de escrituras realizadas y el tiempo máximo de espera de los escritores mediante variables `AtomicLong`.

**Main.java**

La clase `Main` contiene el método principal del programa y se encarga de organizar la simulación.

Sus funciones principales son:

- Crear la base de datos y el gestor de acceso.
- Configurar el modo justo o injusto.
- Crear seis hilos lectores y tres hilos escritores.
- Iniciar todos los hilos.
- Controlar la duración de la simulación.
- Interrumpir los hilos y esperar a que finalicen.
- Mostrar el resultado final de las lecturas, escrituras y el tiempo máximo de espera de los escritores.

#### 5.4. Funcionamiento del hilo monitor y pruebas realizadas

El programa incorpora un hilo llamado `Monitor`, que se ejecuta en segundo plano mediante `setDaemon(true)`.

Este hilo espera dos segundos entre cada actualización y muestra por consola información sobre el estado interno del sistema:

- Número de lectores activos.
- Número de escritores esperando.
- Si existe un escritor activo.

De esta forma se puede observar cómo cambia el acceso a la base de datos mientras se ejecutan los diferentes hilos.

**Pruebas realizadas**

El programa permite ejecutar la simulación en dos modos:

- Modo justo (`justo`): permite comprobar el funcionamiento del bloqueo con prioridad FIFO.
- Modo injusto (`injusto`): permite comparar el comportamiento sin activar el modo justo.

La simulación utiliza seis lectores, tres escritores y una base de datos de diez registros. La duración predeterminada es de treinta segundos.

Al finalizar, se muestran el número de lecturas completadas, el número de escrituras completadas y el tiempo máximo de espera registrado por un escritor.

Estos datos permiten comparar ambos modos y estudiar si el sistema evita la inanición de los escritores.

