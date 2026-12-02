import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Hilo escritor: espera un rato, solicita acceso exclusivo, modifica un
 * registro de la base de datos y libera el acceso, hasta ser interrumpido.
 *
 * Thread-safety: los contadores estáticos son AtomicLong; el acceso a la
 * BaseDatos está protegido por el GestorAcceso (bloqueo de escritura).
 */
public class Escritor extends Thread {

    private static final AtomicLong maxEsperaMs = new AtomicLong(0);
    private static final AtomicLong escrituras = new AtomicLong(0);

    private final GestorAcceso gestor;
    private final BaseDatos bd;
    private final int id;

    /**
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

    /** @return espera máxima registrada por cualquier escritor, en ms */
    public static long getMaxEsperaMs() {
        return maxEsperaMs.get();
    }

    /** @return total de escrituras completadas */
    public static long getEscrituras() {
        return escrituras.get();
    }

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