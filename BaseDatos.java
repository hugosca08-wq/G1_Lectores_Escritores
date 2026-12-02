/**
 * Base de datos compartida en memoria (registros numerados).
 *
 * Thread-safety: esta clase NO se sincroniza a sí misma. Toda llamada a
 * modificar() debe hacerse con el bloqueo de escritura del GestorAcceso y
 * toda llamada a leer() con el de lectura. El ReentrantReadWriteLock
 * garantiza además la visibilidad (happens-before) de las escrituras.
 */
public class BaseDatos {

    private final int[] registros;

    /**
     * @param tamanio número de registros
     */
    public BaseDatos(int tamanio) {
        this.registros = new int[tamanio];
    }

    /**
     * Lee un registro. Requiere acceso de lectura.
     *
     * @param indice posición del registro
     * @return valor actual del registro
     */
    public int leer(int indice) {
        return registros[indice];
    }

    /**
     * Modifica un registro. Requiere acceso exclusivo de escritura.
     *
     * @param indice posición del registro
     * @param valor  nuevo valor
     */
    public void modificar(int indice, int valor) {
        registros[indice] = valor;
    }

    /**
     * @return número de registros
     */
    public int tamanio() {
        return registros.length;
    }
}