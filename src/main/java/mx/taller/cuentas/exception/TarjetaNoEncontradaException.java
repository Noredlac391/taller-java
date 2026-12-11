package mx.taller.cuentas.exception;

public class TarjetaNoEncontradaException
        extends RecursoNoEncontradoException {

    public TarjetaNoEncontradaException(Long id) {
        super("Tarjeta no encontrada con id: " + id);
    }
}