package co.edu.sena.monsterdays.exception;

/**
 * Excepcion lanzada cuando no se encuentra un registro solicitado.
 */
public class RecursoNoEncontradoException extends RuntimeException {

    /**
     * @param mensaje descripcion del error
     */
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
