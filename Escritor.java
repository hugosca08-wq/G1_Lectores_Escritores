import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Hilo escritor de la simulación.
 * <p>
 * Ciclo de vida: espera un tiempo aleatorio, solicita acceso exclusivo al
 * {@link GestorAcceso}, modifica un registro de la {@link BaseDatos} y
 * libera el acceso, y repite hasta ser interrumpido.
 * <p>
 * <b>Thread-safety:</b> los contadores estáticos compartidos por todos los
 * escritores son {@link AtomicLong}. El acceso a la {@code BaseDatos} se
 * protege con el bloqueo de escritura del {@code GestorAcceso}, que se libera
 * siempre en un bloque {@code finally}.
 */
public class Escritor extends Thread {

    /** Mayor tiempo de espera registrado por cualquier escritor, en ms. */
    private static final AtomicLong maxEsperaMs = new AtomicLong(0);

    /** Total de escrituras completadas por todos los escritores. */
    private static final AtomicLong escrituras = new AtomicLong(0);

    private final GestorAcceso gestor;
    private final BaseDatos bd;
    private final int id;

    /**
     * Crea un escritor.
     *
     * @param gestor gestor de acceso compartido
     * @param bd     base de datos compartida
     * @param id     número del escritor (nombre del hilo: "E" + id)
     */
    public Escritor(GestorAcceso gestor, BaseDatos bd, int id) {
        super("E" + id);
        this.gestor = gestor;
        this.bd = bd;
        this.id = id;
    }

    /**
     * Devuelve la mayor espera para obtener el acceso exclusivo.
     *
     * @return espera máxima registrada por cualquier escritor, en ms
     */
    public static long getMaxEsperaMs() {
        return maxEsperaMs.get();
    }

    /**
     * Devuelve el total de escrituras realizadas.
     *
     * @return total de escrituras completadas
     */
    public static long getEscrituras() {
        return escrituras.get();
    }

    /**
     * Ejecuta el ciclo del escritor hasta que el hilo es interrumpido:
     * espera, solicita acceso exclusivo, modifica un registro aleatorio
     * sumándole 1 y libera el acceso. Mide cuánto esperó para actualizar la
     * espera máxima. Si lo interrumpen mientras duerme, termina limpiamente.
     */
    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                Main.dormir(500, 1500);   // tiempo hasta la siguiente petición

                Main.log("SOLICITUD", "Escritor #" + id + " solicita acceso. Escritores en cola: "
                        + (gestor.getEscritoresEsperando() + 1));
                long inicio = System.nanoTime();
                gestor.entrarEscritura();
                try {
                    long esperaMs = (System.nanoTime() - inicio) / 1_000_000;
                    maxEsperaMs.accumulateAndGet(esperaMs, Math::max);

                    // --- SECCIÓN CRÍTICA: acceso exclusivo ---
                    int indice = ThreadLocalRandom.current().nextInt(bd.tamanio());
                    int anterior = bd.leer(indice);
                    int nuevo = anterior + 1;
                    Main.log("ESCRITURA", "Escritor #" + id + " entra de forma EXCLUSIVA (esperó "
                            + esperaMs + " ms). Registro " + indice + ": " + anterior + " -> " + nuevo);
                    Main.dormir(1000, 2000);      // simula el trabajo de escritura
                    bd.modificar(indice, nuevo);
                    escrituras.incrementAndGet();
                    // --- FIN SECCIÓN CRÍTICA ---
                } finally {
                    gestor.salirEscritura();      // siempre se libera
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}