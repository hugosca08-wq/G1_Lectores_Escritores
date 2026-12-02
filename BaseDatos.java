/**
 * Base de datos compartida en memoria, formada por registros numerados.
 * <p>
 * <b>Thread-safety:</b> esta clase <b>no</b> se sincroniza a sí misma; su
 * protección se hace desde {@link GestorAcceso}. Toda llamada a
 * {@link #modificar(int, int)} debe hacerse con el bloqueo de escritura y
 * toda llamada a {@link #leer(int)} con el de lectura. El
 * {@code ReentrantReadWriteLock} del gestor garantiza además la visibilidad
 * (happens-before) de las escrituras para los demás hilos.
 */
public class BaseDatos {

    /** Registros de la base de datos. */
    private final int[] registros;

    /**
     * Crea una base de datos con todos los registros a cero.
     *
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
     * @throws ArrayIndexOutOfBoundsException si el índice no es válido
     */
    public int leer(int indice) {
        return registros[indice];
    }

    /**
     * Modifica un registro. Requiere acceso exclusivo de escritura.
     *
     * @param indice posición del registro
     * @param valor  nuevo valor
     * @throws ArrayIndexOutOfBoundsException si el índice no es válido
     */
    public void modificar(int indice, int valor) {
        registros[indice] = valor;
    }

    /**
     * Devuelve el número de registros. Es un valor fijo, por lo que no
     * necesita bloqueo.
     *
     * @return número de registros
     */
    public int tamanio() {
        return registros.length;
    }
}