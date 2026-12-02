import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Gestiona el acceso concurrente a una base de datos compartida.
 * <p>
 * Permite que varios lectores accedan simultáneamente y garantiza
 * que los escritores tengan acceso exclusivo.
 * <p>
 * En modo justo utiliza un bloqueo con cola FIFO para evitar la inanición
 * de escritores: si hay un escritor esperando, los lectores que llegan
 * después deben esperar detrás de él. El modo injusto existe solo para
 * pruebas comparativas.
 * <p>
 * <b>Thread-safety:</b> todos los métodos pueden invocarse desde múltiples
 * hilos. El acceso al recurso se protege con un {@link ReentrantReadWriteLock}
 * y el contador de escritores en espera es un {@link AtomicInteger}. Los
 * métodos de estado devuelven valores aproximados, pues pueden cambiar
 * justo después de consultarlos.
 */
public class GestorAcceso {

    /** Bloqueo de lectura y escritura. */
    private final ReentrantReadWriteLock lock;

    /** Contador de escritores que están esperando. */
    private final AtomicInteger escritoresEsperando = new AtomicInteger(0);

    /**
     * Crea el gestor en modo justo (recomendado).
     */
    public GestorAcceso() {
        this(true);
    }

    /**
     * Crea el gestor indicando si el bloqueo es justo.
     *
     * @param justo {@code true} = cola FIFO (evita inanición); {@code false} =
     *              modo injusto, solo para pruebas comparativas
     */
    public GestorAcceso(boolean justo) {
        this.lock = new ReentrantReadWriteLock(justo);
    }

    /**
     * Solicita acceso de lectura al recurso compartido.
     * Varios lectores pueden acceder simultáneamente. Bloquea si hay un
     * escritor activo o (en modo justo) un escritor esperando por delante.
     * <p>
     * <b>Thread-safety:</b> seguro desde múltiples hilos. Cada llamada debe
     * emparejarse con {@link #salirLectura()}.
     */
    public void entrarLectura() {
        lock.readLock().lock();
    }

    /**
     * Libera el acceso de lectura. Debe llamarse en un bloque {@code finally}.
     * <p>
     * <b>Thread-safety:</b> solo debe llamarlo el hilo que obtuvo la lectura.
     *
     * @throws IllegalMonitorStateException si el hilo no tenía el bloqueo de lectura
     */
    public void salirLectura() {
        lock.readLock().unlock();
    }

    /**
     * Solicita acceso exclusivo de escritura.
     * Los lectores y otros escritores deberán esperar.
     * <p>
     * <b>Thread-safety:</b> el contador de escritores en espera se incrementa
     * antes de pedir el bloqueo y se decrementa al obtenerlo (o si falla),
     * siempre con operaciones atómicas. Cada llamada debe emparejarse con
     * {@link #salirEscritura()}.
     */
    public void entrarEscritura() {
        escritoresEsperando.incrementAndGet();
        try {
            lock.writeLock().lock();
        } finally {
            escritoresEsperando.decrementAndGet();
        }
    }

    /**
     * Libera el acceso exclusivo de escritura. Debe llamarse en un bloque
     * {@code finally}.
     * <p>
     * <b>Thread-safety:</b> solo debe llamarlo el hilo que obtuvo la escritura.
     *
     * @throws IllegalMonitorStateException si el hilo no tenía el bloqueo de escritura
     */
    public void salirEscritura() {
        lock.writeLock().unlock();
    }

    /**
     * Devuelve el número de lectores activos.
     *
     * @return número de lectores que están leyendo en este momento
     */
    public int getLectoresActivos() {
        return lock.getReadLockCount();
    }

    /**
     * Devuelve el número de escritores esperando.
     *
     * @return número de escritores en espera
     */
    public int getEscritoresEsperando() {
        return escritoresEsperando.get();
    }

    /**
     * Comprueba si existe un escritor activo.
     *
     * @return {@code true} si hay un escritor activo
     */
    public boolean isEscritorActivo() {
        return lock.isWriteLocked();
    }

    /**
     * Devuelve el número aproximado de hilos que están esperando
     * para acceder al bloqueo.
     *
     * @return número estimado de hilos en cola
     */
    public int getHilosEnCola() {
        return lock.getQueueLength();
    }

    /**
     * Comprueba si existen hilos esperando para acceder al bloqueo.
     *
     * @return {@code true} si hay hilos esperando, {@code false} en caso contrario
     */
    public boolean hayHilosEsperando() {
        return lock.hasQueuedThreads();
    }

    /**
     * Comprueba si el bloqueo está configurado en modo justo.
     *
     * @return {@code true} si el bloqueo es justo, {@code false} en caso contrario
     */
    public boolean isModoJusto() {
        return lock.isFair();
    }
}